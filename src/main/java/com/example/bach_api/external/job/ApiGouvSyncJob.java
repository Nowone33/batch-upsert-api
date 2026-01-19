package com.example.bach_api.external.job;

import com.example.bach_api.database.Commune;
import com.example.bach_api.database.CommuneRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ApiGouvSyncJob {

    private static final int BATCH_SIZE = 100;
    private final IGouvCommunesProvider gouvCommunesProvider;
    private final CommuneRepository repository;
    private final Logger logger = LoggerFactory.getLogger(ApiGouvSyncJob.class);
    private final EntityManager entityManager;

    public ApiGouvSyncJob(final IGouvCommunesProvider gouvCommunesProvider, final CommuneRepository repository, EntityManager entityManager) {
        this.gouvCommunesProvider = gouvCommunesProvider;
        this.repository = repository;
        this.entityManager = entityManager;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void apiGouvSyncJob() {
        logger.info("Starting API Gouv Sync Job");

        retrieveAndPersistCommunes();
    }

    @Transactional
    public void retrieveAndPersistCommunes(){
        List<Commune> allCommunes = gouvCommunesProvider.getCommunes();
        logger.info("Retrieving all communes : {}", allCommunes.size());
        long startTime = System.currentTimeMillis();
        saveInBatches(allCommunes);
        long endTime = System.currentTimeMillis();
        logger.info("Sync completed in {} ms", endTime - startTime);
    }

    @Transactional
    public void saveInBatches(List<Commune> communes) {
        for(int i = 0 ; i < communes.size() ; i++){
            entityManager.persist(communes.get(i));
            if(i>0 && i % BATCH_SIZE == 0){
                entityManager.flush();
                entityManager.clear();
            }

        }
        entityManager.flush();
        entityManager.clear();
    }

}
