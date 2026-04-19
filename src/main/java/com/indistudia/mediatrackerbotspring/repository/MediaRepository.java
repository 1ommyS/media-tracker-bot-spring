package com.indistudia.mediatrackerbotspring.repository;

import com.indistudia.mediatrackerbotspring.domain.Media;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class MediaRepository {
    private final EntityManager entityManager;
    
    public void save(Media media) {
        entityManager.persist(media);
    }

    public List<Media> findByQuery(String query) {
        String hql = """
                from Media m
                where lower(m.title) like lower(concat('%', :query, '%'))
                """;

        return entityManager.createQuery(hql, Media.class)
                .setParameter("query", query)
                .getResultList();
    }

    public Optional<Media> findByExternalId(String externalId) {
        String hql = """
                from Media m
                where m.externalId = :externalId
                """;

        return Optional.ofNullable(entityManager.createQuery(hql, Media.class)
                .setParameter("externalId", externalId)
                .getSingleResultOrNull());
    }
}
