package com.indistudia.mediatrackerbotspring.repository;

import com.indistudia.mediatrackerbotspring.domain.User;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class UserRepository {

    private final EntityManager entityManager;

    public Optional<User> findByTelegramId(Long telegramId) {
        return Optional.ofNullable(entityManager.createQuery("from User u where u.telegramId = :telegramId", User.class)
                .setParameter("telegramId", telegramId)
                .getSingleResultOrNull());
    }

    public Optional<User> findById(int id) {
        return Optional.ofNullable(entityManager.find(User.class, id));
    }

    public boolean save(User user) {
        try {
            entityManager.persist(user);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
        return true;
    }
}
