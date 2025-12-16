package com.formation.simplecash_garcia_remi_antoine.adapters.out.persistence;

import com.formation.simplecash_garcia_remi_antoine.domain.model.CompteCourantEntity;
import com.formation.simplecash_garcia_remi_antoine.domain.model.Client;
import com.formation.simplecash_garcia_remi_antoine.domain.ports.out.CompteCourantRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompteCourantRepositoryJpa extends JpaRepository<CompteCourantEntity, Long>, CompteCourantRepository {
    List<CompteCourantEntity> findByClient(Client client);
}
