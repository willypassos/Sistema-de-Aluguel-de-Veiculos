package br.com.alugueldeveiculos.application.dto;

import java.time.LocalDate;

public record CreateRentalDTO(
        String customerId,
        String vehicleId,
        LocalDate startDate,
        LocalDate endDate
) {}