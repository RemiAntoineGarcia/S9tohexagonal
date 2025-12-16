package com.formation.simplecash_garcia_remi_antoine.domain.ports.in;

import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneCreateDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneUpdateDto;

import java.util.List;
import java.util.Optional;

public interface CompteEpargneService {
    List<CompteEpargneDto> findAll();
    Optional<CompteEpargneDto> getById(Long id);
    CompteEpargneDto save(long ownerId, CompteEpargneCreateDto dto);
    Optional<CompteEpargneDto> update(Long id, CompteEpargneUpdateDto dto);
    Optional<CompteEpargneDto> updateMoney(Long id, double money);
    Boolean delete(Long id);
}
