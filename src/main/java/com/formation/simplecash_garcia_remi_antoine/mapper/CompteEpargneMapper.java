package com.formation.simplecash_garcia_remi_antoine.mapper;

import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneCreateDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneUpdateDto;
import com.formation.simplecash_garcia_remi_antoine.domain.model.CompteEpargneEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CompteEpargneMapper {
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "interest", source = "taux")
    CompteEpargneDto toDto(CompteEpargneEntity CompteEpargne);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "taux", source = "interest")
    CompteEpargneEntity ToEntity(CompteEpargneCreateDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "solde", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "taux", source = "interest")
    void updateEntity(@MappingTarget CompteEpargneEntity entity, CompteEpargneUpdateDto dto);
}
