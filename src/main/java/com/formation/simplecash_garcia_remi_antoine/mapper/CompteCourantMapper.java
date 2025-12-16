package com.formation.simplecash_garcia_remi_antoine.mapper;

import com.formation.simplecash_garcia_remi_antoine.dto.*;
import com.formation.simplecash_garcia_remi_antoine.domain.model.Client;
import com.formation.simplecash_garcia_remi_antoine.domain.model.CompteCourantEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CompteCourantMapper {
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "decouverMax", source = "decouvert")
    CompteCourantDto toDto(CompteCourantEntity CompteCourant);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "decouvert", source = "decouverMax")
    CompteCourantEntity ToEntity(CompteCourantCreateDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "solde", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "decouvert", source = "decouverMax")
    void updateEntity(@MappingTarget CompteCourantEntity entity, CompteCourantUpdateDto dto);
}
