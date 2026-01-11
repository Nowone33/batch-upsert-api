package com.example.bach_api.external.job;

import com.example.bach_api.database.Commune;
import com.example.bach_api.database.CommuneRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ApiGouvSyncJob {

    private final IGouvCommunesProvider gouvCommunesProvider;
    private final CommuneRepository repository;
    private final Logger logger = LoggerFactory.getLogger(ApiGouvSyncJob.class);

    public ApiGouvSyncJob(final IGouvCommunesProvider gouvCommunesProvider, final CommuneRepository repository) {
        this.gouvCommunesProvider = gouvCommunesProvider;
        this.repository = repository;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void apiGouvSyncJob() {
        logger.info("Starting API Gouv Sync Job");

        retrieveAndPersistCommunes();
    }

    private void retrieveAndPersistCommunes(){
        List<Commune> allCommunes = gouvCommunesProvider.getCommunes();
        logger.info("Retrieving all communes : {}", allCommunes.size());


        long startTime = System.currentTimeMillis();
        for (Commune commune : allCommunes) {
            try{
                repository.save(commune);
                logger.info("Persisted commune : {}", commune.getNom());
            } catch (Exception e){
                logger.error("Echec sauvegarde de la commune : {}, {}",commune, e.getMessage());
            }
        }
        long endTime = System.currentTimeMillis();
        logger.info("Sync completed in {} ms", endTime - startTime);

        /*long startTime = System.currentTimeMillis();
        repository.saveAll(allCommunes);
        long endTime = System.currentTimeMillis();
        logger.info("Sync completed in {} ms", endTime - startTime);*/
    }

}
