package com.example.bach_api.api;

import com.example.bach_api.api.dtos.CommuneDto;
import com.example.bach_api.domain.models.Commune;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommuneMapperDto {

    CommuneDto toDto(Commune commune);

    Commune toDomain(CommuneDto communeDto);
}
