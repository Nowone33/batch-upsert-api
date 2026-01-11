package com.example.bach_api.external.job;

import com.example.bach_api.database.Commune;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange
public interface IGouvCommunesProvider {

    @GetExchange("/communes")
    List<Commune> getCommunes();
}
