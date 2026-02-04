package com.example.bach_api.infrastructure.database;


import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;


import java.util.List;

@Entity
@Table
public class CommuneEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "com_seq")
    @SequenceGenerator(name="com_seq", sequenceName = "com_seq", allocationSize = 100)
    private long id;
    @Column(unique = true, nullable = false)
    private String code;
    private String nom;
    private String codeDepartement;
    private String siren;
    private String codeEpci;
    private String codeRegion;
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> codesPostaux;
    private long population;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getCodeDepartement() {
        return codeDepartement;
    }

    public void setCodeDepartement(String codeDepartement) {
        this.codeDepartement = codeDepartement;
    }

    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getCodeEpci() {
        return codeEpci;
    }

    public void setCodeEpci(String codeEpci) {
        this.codeEpci = codeEpci;
    }

    public String getCodeRegion() {
        return codeRegion;
    }

    public void setCodeRegion(String codeRegion) {
        this.codeRegion = codeRegion;
    }

    public List<String> getCodesPostaux() {
        return codesPostaux;
    }

    public void setCodesPostaux(List<String> codesPostaux) {
        this.codesPostaux = codesPostaux;
    }

    public long getPopulation() {
        return population;
    }

    public void setPopulation(long population) {
        this.population = population;
    }
}
