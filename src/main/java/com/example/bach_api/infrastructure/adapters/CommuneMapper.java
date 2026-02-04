package com.example.bach_api.infrastructure.adapters;


import com.example.bach_api.domain.models.Commune;
import com.example.bach_api.infrastructure.database.CommuneEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CommuneMapper {

    Commune toDomain(CommuneEntity communeEntity);


    CommuneEntity toEntity(Commune commune);

}
