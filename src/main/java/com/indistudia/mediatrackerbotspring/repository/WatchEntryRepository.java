package com.indistudia.mediatrackerbotspring.repository;

import com.indistudia.mediatrackerbotspring.domain.WatchEntry;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class WatchEntryRepository {
    private final EntityManager entityManager;

    public Optional<WatchEntry> findByUserAndMedia(Long userId, Long mediaId) {
        String hql = """
                from WatchEntry we
                where we.user.id = :userId and we.media.id = :mediaId
                """;

        return Optional.ofNullable(entityManager.createQuery(hql, WatchEntry.class)
                .setParameter("userId", userId)
                .setParameter("mediaId", mediaId)
                .getSingleResultOrNull());
    }

    public void save(WatchEntry watchEntry) {
        entityManager.persist(watchEntry);
    }

    public List<WatchEntry> findLatestByUserId(Long userId, int limit) {
        String hql = """
                from WatchEntry we
                join fetch we.media
                where we.user.id = :userId
                order by we.statusChangedAt desc
                """;

        return entityManager.createQuery(hql, WatchEntry.class)
                .setParameter("userId", userId)
                .setMaxResults(limit)
                .getResultList();
    }
}
