package br.com.alugueldeveiculos.domain.repositories;

import br.com.alugueldeveiculos.domain.entities.Customer;

import java.util.Optional;

public interface ICustomerRepository {
    Optional<Customer> findById(String customerId);

    void save(Customer customer);

    void delete(String customerId);
}