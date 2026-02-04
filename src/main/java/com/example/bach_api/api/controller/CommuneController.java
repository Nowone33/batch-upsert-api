package com.example.bach_api.api.controller;

import com.example.bach_api.api.CommuneMapperDto;
import com.example.bach_api.api.dtos.CommuneDto;
import com.example.bach_api.domain.models.Commune;
import com.example.bach_api.domain.ports.primary.CommunePrimaryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/commune")
public class CommuneController {

    private final CommunePrimaryPort primaryPort;
    private final Logger LOGGER = LoggerFactory.getLogger(CommuneController.class);
    private final CommuneMapperDto communeMapperDto;
    public CommuneController(CommunePrimaryPort primaryPort, CommuneMapperDto communeMapperDto) {
        this.primaryPort = primaryPort;
        this.communeMapperDto = communeMapperDto;
    }

    @GetMapping
    public ResponseEntity<List<CommuneDto>> getCommunes() {
        LOGGER.info("[CONTROLLER] - Requête GET ALL --");
        List<CommuneDto> communes = primaryPort.getAll().stream().map(communeMapperDto::toDto).toList();
        LOGGER.info("[CONTROLLER] - Requête GET ALL length = {} --", communes.size());
        return  ResponseEntity.ok(communes);

    }

    @GetMapping("/emptyEpci")
    public ResponseEntity<List<CommuneDto>> getEmptyEpci() {
        LOGGER.info("[CONTROLLER] - Requête GET Empty EPCI --");
        List<CommuneDto> communes = primaryPort.getCommuneWithEmptyEPCI().stream().map(communeMapperDto::toDto).toList();
        LOGGER.info("[CONTROLLER] - Requête GET Empty EPCI length = {} --", communes.size());
        return ResponseEntity.ok(communes);
    }

    @GetMapping("/emptySiren")
    public ResponseEntity<List<CommuneDto>> getEmptySiren() {
        LOGGER.info("[CONTROLLER] - Requête GET Empty Siren --");
        List<CommuneDto> communes = primaryPort.getCommuneWithEmptySiren().stream().map(communeMapperDto::toDto).toList();
        LOGGER.info("[CONTROLLER] - Requête GET Empty Siren length = {} --", communes.size());
        return ResponseEntity.ok(communes);
    }

}
