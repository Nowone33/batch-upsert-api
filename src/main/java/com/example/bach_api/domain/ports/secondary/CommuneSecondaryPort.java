package com.example.bach_api.domain.ports.secondary;

import com.example.bach_api.domain.models.Commune;

import java.util.List;

public interface CommuneSecondaryPort {

    void saveAll(List<Commune> communes);
    List<Commune> getAll();
    List<Commune> getCommuneWithEmptyEPCI();
    List<Commune> getCommuneWithEmptySiren();
}
