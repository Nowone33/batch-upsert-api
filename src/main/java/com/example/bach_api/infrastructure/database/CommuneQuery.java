package com.example.bach_api.infrastructure.database;

import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional(readOnly = true)
public class CommuneQuery   {

    private final JPAQueryFactory queryFactory;
    private final QCommuneEntity qCommuneEntity = QCommuneEntity.communeEntity;

    public CommuneQuery(EntityManager entityManager) {
        this.queryFactory = new JPAQueryFactory(entityManager);
    }

    public List<CommuneEntity> findAll() {
        return queryFactory.selectFrom(qCommuneEntity)
                .fetch();
    }

    public List<CommuneEntity> findAllWithEmptySiren() {
        return queryFactory.selectFrom(qCommuneEntity)
                .where(qCommuneEntity.siren.isNull())
                .fetch();
    }

    public List<CommuneEntity> findAllWithEmptyEPCI() {
        return queryFactory.selectFrom(qCommuneEntity)
                .where(qCommuneEntity.codeEpci.isNull())
                .fetch();
    }


}
