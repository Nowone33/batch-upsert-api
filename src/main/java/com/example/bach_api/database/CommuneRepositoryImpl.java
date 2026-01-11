package com.example.bach_api.database;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CommuneRepositoryImpl implements CommuneRepository{

    @PersistenceContext
    private EntityManager entityManager;

    /*
    * pour 35000 communes 54 secondes*/
    @Override
    @Transactional
    public void save(Commune entity) {
        entityManager.persist(entity);
        entityManager.flush();
        entityManager.clear();
    }

    // batch Insert
    /*Seulement 8 sec*/
    @Override
    @Transactional
    public void saveAll(List<Commune> communes) {
        int batchSize = 100;
        for(int i = 0; i < communes.size(); i++) {
            entityManager.persist(communes.get(i));

            //On vide le cache Hibernate tous les 100 éléments
            if(i % batchSize == 0 && i > 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }
        //Un dernier flush pour les éléments restants
        entityManager.flush();
        entityManager.clear();
    }

    /*POUR l'UPSERT -> Insert si non présent et modifie si ca a changé
    cela prend 15 sec
    @Override
    @Transactional
    public void saveAll(List<Commune> communes) {
        int batchSize = 100;
        for (int i = 0; i < communes.size(); i++) {
            entityManager.merge(communes.get(i));   // passe de persist à merge

            //On vide le cache Hibernate tous les 100 éléments
            if (i % batchSize == 0 && i > 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }
        //Un dernier flush pour les éléments restants
        entityManager.flush();
        entityManager.clear();
    }*/


}
