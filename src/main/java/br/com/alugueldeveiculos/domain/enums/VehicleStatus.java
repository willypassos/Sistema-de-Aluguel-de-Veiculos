package br.com.alugueldeveiculos.domain.enums;

public enum VehicleStatus {
    AVAILABLE("Disponível"),
    RENTED("Alugado"),
    MAINTENANCE("Manutenção"),
    UNAVAILABLE("Indisponível");

    private final String descricao;

    VehicleStatus(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isAvailableForRent() {
        return this == AVAILABLE;
    }
}