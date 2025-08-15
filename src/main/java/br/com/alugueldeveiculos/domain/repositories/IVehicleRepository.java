package br.com.alugueldeveiculos.domain.repositories;

import br.com.alugueldeveiculos.domain.entities.Vehicle;
import br.com.alugueldeveiculos.domain.enums.VehicleStatus;

import java.util.List;
import java.util.Optional;

public interface IVehicleRepository {

    Optional<Vehicle> findById(String id);

    List<Vehicle> findAll();

    void save(Vehicle vehicle);

    void delete(String id);

    Optional<Vehicle> findByLicensePlate(String licensePlate);

    void updateStatus(String id, VehicleStatus status);
}