package com.example.bach_api.domain.ports.primary;

import com.example.bach_api.domain.models.Commune;

import java.util.List;

public interface CommunePrimaryPort {

    void saveAll(List<Commune> communes);
    List<Commune> getAll();
    List<Commune> getCommuneWithEmptyEPCI();
    List<Commune> getCommuneWithEmptySiren();
}
