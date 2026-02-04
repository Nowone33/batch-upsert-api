package com.example.bach_api.domain.services;

import com.example.bach_api.domain.models.Commune;
import com.example.bach_api.domain.ports.primary.CommunePrimaryPort;
import com.example.bach_api.domain.ports.secondary.CommuneSecondaryPort;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CommuneService implements CommunePrimaryPort {

    private final CommuneSecondaryPort communeSecondaryPort;

    public CommuneService(CommuneSecondaryPort communeSecondaryPort) {
        this.communeSecondaryPort = communeSecondaryPort;
    }

    @Override
    public void saveAll(List<Commune> communes) {
        communeSecondaryPort.saveAll(communes);
    }

    @Override
    public List<Commune> getAll() {
        return communeSecondaryPort.getAll();
    }

    @Override
    public List<Commune> getCommuneWithEmptyEPCI() {
        return communeSecondaryPort.getCommuneWithEmptyEPCI();
    }

    @Override
    public List<Commune> getCommuneWithEmptySiren() {
        return communeSecondaryPort.getCommuneWithEmptySiren();
    }
}
