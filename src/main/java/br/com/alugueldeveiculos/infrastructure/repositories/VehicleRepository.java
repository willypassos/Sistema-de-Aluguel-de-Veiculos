package br.com.alugueldeveiculos.infrastructure.repositories;

import br.com.alugueldeveiculos.domain.entities.Vehicle;
import br.com.alugueldeveiculos.domain.enums.VehicleStatus;
import br.com.alugueldeveiculos.domain.repositories.IVehicleRepository;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Repository
public class VehicleRepository implements IVehicleRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<Vehicle> findById(String id) {
        return Optional.ofNullable(entityManager.find(Vehicle.class, id));
    }

    @Override
    public List<Vehicle> findAll() {
        return entityManager.createQuery("FROM Vehicle", Vehicle.class).getResultList();
    }

    @Override
    public void save(Vehicle vehicle) {
        if (entityManager.contains(vehicle)) {
            entityManager.merge(vehicle);
        } else {
            entityManager.persist(vehicle);
        }
    }

    @Override
    public void delete(String id) {
        Vehicle vehicle = entityManager.find(Vehicle.class, id);
        if (vehicle != null) {
            entityManager.remove(vehicle);
        }
    }

    @Override
    public Optional<Vehicle> findByLicensePlate(String licensePlate) {
        return entityManager.createQuery("FROM Vehicle v WHERE v.licensePlate = :licensePlate", Vehicle.class)
                .setParameter("licensePlate", licensePlate)
                .getResultList()
                .stream()
                .findFirst();
    }

    @Override
    public void updateStatus(String id, VehicleStatus status) {
        Vehicle vehicle = entityManager.find(Vehicle.class, id);
        if (vehicle != null) {
            vehicle.setStatus(status);
            entityManager.merge(vehicle);
        }
    }
}