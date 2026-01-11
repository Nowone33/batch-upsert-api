package com.example.bach_api.database;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CommuneRepositoryImpl implements CommuneRepository{

    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    public CommuneRepositoryImpl(JdbcTemplate jdbcTemplate, ObjectMapper objectMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void save(Commune commune) {
        String sql = "insert into commune (code, nom, code_departement, siren, code_epci, code_region, codes_postaux, population) "+
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";


        String codesPostauxJson;
        try{
            codesPostauxJson = objectMapper.writeValueAsString(commune.getCodesPostaux());
        } catch (Exception e) {
            codesPostauxJson = "[]";
        }

        jdbcTemplate.update(sql,
                commune.getCode(),
                commune.getNom(),
                commune.getCodeDepartement(),
                commune.getSiren(),
                commune.getCodeEpci(),
                commune.getCodeRegion(),
                codesPostauxJson,
                commune.getPopulation()
        );
    }

    @Override
    @Transactional
    public void saveAll(List<Commune> communes) {
        String sql = "INSERT INTO commune (code, nom, code_departement, siren, code_epci, code_region, codes_postaux, population) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE " +
                "nom = VALUES(nom), code_departement = VALUES(code_departement), siren = VALUES(siren), " +
                "code_epci = VALUES(code_epci), code_region = VALUES(code_region), " +
                "codes_postaux = VALUES(codes_postaux), population = VALUES(population)";

        jdbcTemplate.batchUpdate(sql, communes, 100, (ps, commune) -> {
            ps.setString(1, commune.getCode());
            ps.setString(2, commune.getNom());
            ps.setString(3, commune.getCodeDepartement());
            ps.setString(4, commune.getSiren());
            ps.setString(5, commune.getCodeEpci());
            ps.setString(6, commune.getCodeRegion());

            // On transforme la List en String JSON (ex: ["75001", "75002"])
            try {
                ps.setString(7, objectMapper.writeValueAsString(commune.getCodesPostaux()));
            } catch (Exception e) {
                ps.setString(7, "[]");
            }

            ps.setLong(8, commune.getPopulation());
        });
    }
}
