package com.example.bach_api.api.dtos;


import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import jakarta.annotation.Nullable;
import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
@JsonDeserialize
@JsonSerialize
public interface CommuneDto {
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
