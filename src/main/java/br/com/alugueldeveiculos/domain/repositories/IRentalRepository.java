package br.com.alugueldeveiculos.domain.repositories;

import br.com.alugueldeveiculos.domain.entities.Rental;

import java.util.Optional;

public interface IRentalRepository {
    Optional<Rental> findById(Long id);
    void save(Rental rental);
    void deleteById(Long id);
}