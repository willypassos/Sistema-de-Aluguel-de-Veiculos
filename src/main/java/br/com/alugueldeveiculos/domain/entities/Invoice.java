package br.com.alugueldeveiculos.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Invoice {
    private String id;
    private Customer customer;
    private Vehicle vehicle;
    private LocalDate rentalPeriodStart;
    private LocalDate rentalPeriodEnd;
    private BigDecimal totalAmount;
    private BigDecimal discount;
    private BigDecimal finalAmount;

    public Invoice(String id, Customer customer, Vehicle vehicle, LocalDate rentalPeriodStart, LocalDate rentalPeriodEnd, BigDecimal totalAmount, BigDecimal discount) {
        this.id = id;
        this.customer = customer;
        this.vehicle = vehicle;
        this.rentalPeriodStart = rentalPeriodStart;
        this.rentalPeriodEnd = rentalPeriodEnd;
        this.totalAmount = totalAmount;
        this.discount = discount;
        this.finalAmount = totalAmount.subtract(discount);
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

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public LocalDate getRentalPeriodStart() {
        return rentalPeriodStart;
    }

    public void setRentalPeriodStart(LocalDate rentalPeriodStart) {
        this.rentalPeriodStart = rentalPeriodStart;
    }

    public LocalDate getRentalPeriodEnd() {
        return rentalPeriodEnd;
    }

    public void setRentalPeriodEnd(LocalDate rentalPeriodEnd) {
        this.rentalPeriodEnd = rentalPeriodEnd;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(BigDecimal finalAmount) {
        this.finalAmount = finalAmount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Invoice invoice = (Invoice) o;
        return Objects.equals(id, invoice.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return ", customer=" + customer +
                ", vehicle=" + vehicle +
                ", rentalPeriodStart=" + rentalPeriodStart +
                ", rentalPeriodEnd=" + rentalPeriodEnd +
                ", totalAmount=" + totalAmount +
                ", discount=" + discount +
                ", finalAmount=" + finalAmount +
                '}';
    }
}