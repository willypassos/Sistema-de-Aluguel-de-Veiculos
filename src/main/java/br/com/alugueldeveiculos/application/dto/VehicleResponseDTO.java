package br.com.alugueldeveiculos.application.dto;

public record VehicleResponseDTO(
        Long id,
        String brand,
        String model,
        String status
) {}