package br.com.alugueldeveiculos.domain.services;

import br.com.alugueldeveiculos.domain.entities.Vehicle;
import br.com.alugueldeveiculos.domain.valueobjects.VehicleClass;

import java.math.BigDecimal;

public class PricingService {

    public BigDecimal calculateDailyRate(Vehicle vehicle) {
        VehicleClass vehicleClass = vehicle.getVehicleClass();
        String className = vehicleClass.getName();

        switch (className.toLowerCase()) {
            case "premium":
                return BigDecimal.valueOf(150);
            case "sedan":
                return BigDecimal.valueOf(100);
            case "hatch":
                return BigDecimal.valueOf(80);
            default:
                throw new IllegalArgumentException("Classe de veículo desconhecida: " + className);
        }
    }
}