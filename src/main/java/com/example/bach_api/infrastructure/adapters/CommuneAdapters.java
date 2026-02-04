package com.example.bach_api.infrastructure.adapters;

import com.example.bach_api.domain.models.Commune;
import com.example.bach_api.domain.ports.secondary.CommuneSecondaryPort;
import com.example.bach_api.infrastructure.database.CommuneEntity;
import com.example.bach_api.infrastructure.database.CommuneQuery;
import com.example.bach_api.infrastructure.database.CommuneRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CommuneAdapters implements CommuneSecondaryPort {

    private final CommuneRepository communeRepository;
    private final CommuneMapper communeMapper;
    private final CommuneQuery communeQuery;


    public CommuneAdapters(CommuneRepository communeRepository, CommuneMapper communeMapper, CommuneQuery communeQuery) {
        this.communeRepository = communeRepository;
        this.communeMapper = communeMapper;
        this.communeQuery = communeQuery;
    }


    @Override
    public void saveAll(List<Commune> communes) {
        List<CommuneEntity> entities = communes.stream()
                        .map(communeMapper::toEntity)
                                .toList();
        communeRepository.saveAll(entities);
    }

    @Override
    public List<Commune> getAll() {
        return communeQuery.findAll().stream().map(communeMapper::toDomain).toList();
    }

    @Override
    public List<Commune> getCommuneWithEmptyEPCI() {
        return communeQuery.findAllWithEmptyEPCI().stream().map(communeMapper::toDomain).toList();
    }

    @Override
    public List<Commune> getCommuneWithEmptySiren() {
        return communeQuery.findAllWithEmptySiren().stream().map(communeMapper::toDomain).toList();
    }
}
