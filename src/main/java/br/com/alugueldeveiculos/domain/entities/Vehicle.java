package br.com.alugueldeveiculos.domain.entities;

import br.com.alugueldeveiculos.domain.valueobjects.VehicleClass;
import br.com.alugueldeveiculos.domain.enums.VehicleStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Vehicle {
    private String id;
    private String brand;
    private String model;
    private Integer year;
    private String licensePlate;
    private VehicleClass vehicleClass;
    private VehicleStatus status;
    private List<MaintenanceRecord> maintenanceHistory; // Histórico de manutenções
    private Integer quilometragem; // Quilometragem

    public Vehicle(String id, String brand, String model, Integer year, String licensePlate, VehicleClass vehicleClass) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
        this.vehicleClass = vehicleClass;
        this.status = VehicleStatus.AVAILABLE; // Status inicial
        this.maintenanceHistory = new ArrayList<>(); // Inicializa com lista vazia
        this.quilometragem = 0; // Quilometragem inicial
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public VehicleClass getVehicleClass() {
        return vehicleClass;
    }

    public void setVehicleClass(VehicleClass vehicleClass) {
        this.vehicleClass = vehicleClass;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public void setStatus(VehicleStatus status) {
        this.status = status;
    }


    public List<MaintenanceRecord> getMaintenanceHistory() {
        return maintenanceHistory;
    }

    public void addMaintenanceRecord(MaintenanceRecord record) {
        this.maintenanceHistory.add(record);
    }


    public int getQuilometragem() {
        return quilometragem;
    }

    public void setQuilometragem(Integer quilometragem) {
        if (quilometragem < this.quilometragem) {
            throw new IllegalArgumentException("A quilometragem não pode ser reduzida.");
        }
        this.quilometragem = quilometragem;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(id, vehicle.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "id='" + id + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", licensePlate='" + licensePlate + '\'' +
                ", vehicleClass=" + vehicleClass +
                ", status=" + status +
                '}';
    }
}