package com.example.bach_api.database;


import java.util.List;

public interface CommuneRepository {

    void save(Commune commune);
    void saveAll(List<Commune> communes);
}
