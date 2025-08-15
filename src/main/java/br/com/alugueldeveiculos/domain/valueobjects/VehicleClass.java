package br.com.alugueldeveiculos.domain.valueobjects;

import java.util.Objects;

public class VehicleClass {
    private final String name;

    public VehicleClass(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Vehicle class name cannot be null or empty");
        }
        if (!isValidClass(name)) {
            throw new IllegalArgumentException("Invalid vehicle class: " + name);
        }
        this.name = name;
    }

    private boolean isValidClass(String name) {
        return name.equalsIgnoreCase("Premium") ||
                name.equalsIgnoreCase("Sedan") ||
                name.equalsIgnoreCase("Hatch");
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VehicleClass that = (VehicleClass) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}