package com.example.bach_api.domain.models;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import jakarta.annotation.Nullable;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonDeserialize
@JsonSerialize
public interface Commune {

    String getCode();
    String getNom();
    String getCodeDepartement();
    @Nullable
    String getSiren();
    @Nullable
    String getCodeEpci();
    String getCodeRegion();
    List<String> getCodesPostaux();
    long getPopulation();

}
