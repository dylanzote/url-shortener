package com.portagecybertech.urlshortenerservice.models.entity;

import com.portagecybertech.urlshortenerservice.audit.Auditable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "url_entity")
public class UrlEntity extends Auditable {

    @Id
    private String id;

    @Column(nullable = false, unique = true, length = 2048)
    private String originalUrl;

    @Column(nullable = false, unique = true, length = 10)
    private String shortCode;

    public static UrlEntity buildUrlEntity(String originalUrl, String shortCode) {
        return UrlEntity.builder()
                .id(UUID.randomUUID().toString())
                .originalUrl(originalUrl)
                .shortCode(shortCode)
                .build();
    }
}
