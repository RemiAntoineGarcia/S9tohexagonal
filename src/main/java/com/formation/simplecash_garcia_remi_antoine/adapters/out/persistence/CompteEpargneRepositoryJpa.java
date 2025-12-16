package com.formation.simplecash_garcia_remi_antoine.adapters.out.persistence;

import com.formation.simplecash_garcia_remi_antoine.domain.model.CompteEpargneEntity;
import com.formation.simplecash_garcia_remi_antoine.domain.model.Client;
import com.formation.simplecash_garcia_remi_antoine.domain.ports.out.CompteEpargneRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompteEpargneRepositoryJpa extends JpaRepository<CompteEpargneEntity, Long>, CompteEpargneRepository {
    List<CompteEpargneEntity> findByClient(Client client);
}
