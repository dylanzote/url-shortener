package com.portagecybertech.urlshortenerservice.repository;

import com.portagecybertech.urlshortenerservice.models.entity.UrlEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlEntity, String> {

    Optional<UrlEntity> findByOriginalUrl(String originalUrl);
    Optional<UrlEntity> findByShortCode(String shortCode);

    boolean existsByShortCode(String shortCode);
}
