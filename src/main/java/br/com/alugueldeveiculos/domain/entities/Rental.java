package br.com.alugueldeveiculos.domain.entities;

import br.com.alugueldeveiculos.domain.enums.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Rental {
    private String id;
    private Customer customer;
    private String vehicleId;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalAmount;
    private RentalStatus status;

    public Rental(String id, Customer customer, String vehicleId, LocalDate startDate, LocalDate endDate, BigDecimal totalAmount) {
        this.id = id;
        this.customer = customer;
        this.vehicleId = vehicleId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalAmount = totalAmount;
        this.status = RentalStatus.ACTIVE;
    }

    public void finalizeRental() {
        this.status = RentalStatus.FINALIZED;
    }

    public void cancelRental() {
        this.status = RentalStatus.CANCELED;
    }

    // Getters e Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public RentalStatus getStatus() {
        return status;
    }

    public void setStatus(RentalStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Rental rental = (Rental) o;
        return Objects.equals(id, rental.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "id='" + id + '\'' +
                ", customer=" + customer +
                ", vehicleId='" + vehicleId + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", totalAmount=" + totalAmount +
                ", status=" + status +
                '}';
    }
}