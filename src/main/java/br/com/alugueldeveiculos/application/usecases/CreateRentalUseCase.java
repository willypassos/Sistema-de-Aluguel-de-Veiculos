package br.com.alugueldeveiculos.application.usecases;

import br.com.alugueldeveiculos.application.dto.CreateRentalDTO;
import br.com.alugueldeveiculos.domain.entities.Customer;
import br.com.alugueldeveiculos.domain.entities.Rental;
import br.com.alugueldeveiculos.domain.entities.Vehicle;
import br.com.alugueldeveiculos.domain.enums.VehicleStatus;
import br.com.alugueldeveiculos.domain.repositories.ICustomerRepository;
import br.com.alugueldeveiculos.domain.repositories.IRentalRepository;
import br.com.alugueldeveiculos.domain.repositories.IVehicleRepository;
import br.com.alugueldeveiculos.domain.services.PricingService;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class CreateRentalUseCase {
    private final IVehicleRepository vehicleRepository;
    private final ICustomerRepository customerRepository;
    private final IRentalRepository rentalRepository;
    private final PricingService pricingService;

    public CreateRentalUseCase(
            IVehicleRepository vehicleRepository,
            ICustomerRepository customerRepository,
            IRentalRepository rentalRepository,
            PricingService pricingService) {
        this.vehicleRepository = vehicleRepository;
        this.customerRepository = customerRepository;
        this.rentalRepository = rentalRepository;
        this.pricingService = pricingService;
    }

    public void execute(CreateRentalDTO rentalDTO) {

        Optional<Customer> optionalCustomer = customerRepository.findById(rentalDTO.customerId());
        if (optionalCustomer.isEmpty()) {
            throw new IllegalArgumentException("Cliente não encontrado com o ID: " + rentalDTO.customerId());
        }
        Customer customer = optionalCustomer.get();

        Optional<Vehicle> optionalVehicle = vehicleRepository.findById(rentalDTO.vehicleId());
        if (optionalVehicle.isEmpty()) {
            throw new IllegalArgumentException("Veículo não encontrado com o ID: " + rentalDTO.vehicleId());
        }
        Vehicle vehicle = optionalVehicle.get();

        if (!vehicle.getStatus().equals(VehicleStatus.AVAILABLE)) {
            throw new IllegalStateException("Veículo não está disponível para aluguel.");
        }

        vehicle.setStatus(VehicleStatus.RENTED);
        vehicleRepository.save(vehicle);

        long rentalDays = ChronoUnit.DAYS.between(rentalDTO.startDate(), rentalDTO.endDate());
        if (rentalDays < 1) {
            throw new IllegalArgumentException("O período de aluguel deve ser de pelo menos 1 dia.");
        }
        BigDecimal dailyRate = pricingService.calculateDailyRate(vehicle);
        BigDecimal totalAmount = dailyRate.multiply(BigDecimal.valueOf(rentalDays));

        Rental rental = new Rental(
                rentalDTO.vehicleId(),
                customer,
                rentalDTO.vehicleId(),
                rentalDTO.startDate(),
                rentalDTO.endDate(),
                totalAmount
        );

        rentalRepository.save(rental);
    }
}