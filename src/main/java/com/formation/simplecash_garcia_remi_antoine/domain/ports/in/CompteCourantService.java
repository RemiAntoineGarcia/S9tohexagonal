package com.formation.simplecash_garcia_remi_antoine.domain.ports.in;

import com.formation.simplecash_garcia_remi_antoine.dto.CompteCourantCreateDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteCourantDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteCourantUpdateDto;

import java.util.List;
import java.util.Optional;

public interface CompteCourantService {
    List<CompteCourantDto> findAll();
    Optional<CompteCourantDto> getById(Long id);
    CompteCourantDto save(long ownerId, CompteCourantCreateDto dto);
    Optional<CompteCourantDto> update(Long id, CompteCourantUpdateDto dto);
    Optional<CompteCourantDto> updateMoney(Long id, double money);
    Boolean delete(Long id);
}
