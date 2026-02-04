package com.example.bach_api.infrastructure.external.client;

import com.example.bach_api.infrastructure.database.CommuneEntity;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange
public interface IGouvCommunesProvider {

    @GetExchange("/communes")
    List<CommuneEntity> getCommunes();
}
