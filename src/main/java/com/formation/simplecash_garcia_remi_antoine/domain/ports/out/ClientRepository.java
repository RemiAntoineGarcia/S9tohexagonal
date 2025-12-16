package com.formation.simplecash_garcia_remi_antoine.domain.ports.out;

import com.formation.simplecash_garcia_remi_antoine.domain.model.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepository {
    List<Client> findAll();
    Optional<Client> findById(Long id);
    Optional<Client> findByFirstName(String firstName);
    Client save(Client client);
    void delete(Client client);
}
