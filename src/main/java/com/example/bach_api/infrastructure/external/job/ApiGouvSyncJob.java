package com.example.bach_api.infrastructure.external.job;

import com.example.bach_api.infrastructure.database.CommuneEntity;
import com.example.bach_api.infrastructure.database.CommuneRepository;
import com.example.bach_api.infrastructure.external.client.IGouvCommunesProvider;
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
        List<CommuneEntity> allCommuneEntities = gouvCommunesProvider.getCommunes();
        logger.info("Retrieving all communes : {}", allCommuneEntities.size());
        long startTime = System.currentTimeMillis();
        saveInBatches(allCommuneEntities);
        long endTime = System.currentTimeMillis();
        logger.info("Sync completed in {} ms", endTime - startTime);
    }

    @Transactional
    public void saveInBatches(List<CommuneEntity> communeEntities) {
        for(int i = 0; i < communeEntities.size() ; i++){
            entityManager.persist(communeEntities.get(i));
            if(i>0 && i % BATCH_SIZE == 0){
                entityManager.flush();
                entityManager.clear();
            }

        }
        entityManager.flush();
        entityManager.clear();
    }

}
