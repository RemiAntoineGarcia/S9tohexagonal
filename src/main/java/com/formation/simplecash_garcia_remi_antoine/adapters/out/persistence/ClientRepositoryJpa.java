package com.formation.simplecash_garcia_remi_antoine.adapters.out.persistence;

import com.formation.simplecash_garcia_remi_antoine.domain.model.Client;
import com.formation.simplecash_garcia_remi_antoine.domain.ports.out.ClientRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepositoryJpa extends JpaRepository<Client, Long>, ClientRepository {
    Optional<Client> findByFirstName(String firstName);
}
