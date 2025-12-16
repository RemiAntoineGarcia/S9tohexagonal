package com.formation.simplecash_garcia_remi_antoine.domain.ports.out;

import com.formation.simplecash_garcia_remi_antoine.domain.model.CompteEpargneEntity;
import com.formation.simplecash_garcia_remi_antoine.domain.model.Client;

import java.util.List;
import java.util.Optional;

public interface CompteEpargneRepository {
    List<CompteEpargneEntity> findAll();
    Optional<CompteEpargneEntity> findById(Long id);
    List<CompteEpargneEntity> findByClient(Client client);
    CompteEpargneEntity save(CompteEpargneEntity entity);
    void delete(CompteEpargneEntity entity);
}
