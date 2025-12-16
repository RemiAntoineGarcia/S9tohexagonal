package com.formation.simplecash_garcia_remi_antoine.domain.ports.out;

import com.formation.simplecash_garcia_remi_antoine.domain.model.CompteCourantEntity;
import com.formation.simplecash_garcia_remi_antoine.domain.model.Client;

import java.util.List;
import java.util.Optional;

public interface CompteCourantRepository {
    List<CompteCourantEntity> findAll();
    Optional<CompteCourantEntity> findById(Long id);
    List<CompteCourantEntity> findByClient(Client client);
    CompteCourantEntity save(CompteCourantEntity entity);
    void delete(CompteCourantEntity entity);
}
