package br.com.alugueldeveiculos.domain.entities;

import java.time.LocalDate;
import java.util.Objects;

public class MaintenanceRecord {
    private String description; // descrição da manutenção
    private LocalDate date; // data da manutenção

    public MaintenanceRecord(String description, LocalDate date) {
        this.description = description;
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MaintenanceRecord that = (MaintenanceRecord) o;
        return Objects.equals(description, that.description) && Objects.equals(date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, date);
    }
    @Override
    public String toString() {
        return "MaintenanceRecord{" +
                "description='" + description + '\'' +
                ", date=" + date +
                '}';
    }
}