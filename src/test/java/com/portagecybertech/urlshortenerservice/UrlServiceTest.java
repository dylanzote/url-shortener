package com.portagecybertech.urlshortenerservice;

import com.portagecybertech.urlshortenerservice.encryption.ShaEncryption;
import com.portagecybertech.urlshortenerservice.exceptions.FunctionalError;
import com.portagecybertech.urlshortenerservice.models.entity.UrlEntity;
import com.portagecybertech.urlshortenerservice.repository.UrlRepository;
import com.portagecybertech.urlshortenerservice.service.IUrlService;
import com.portagecybertech.urlshortenerservice.service.UrlServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UrlServiceTest {

    @Mock
    private UrlRepository urlRepository;

    @Mock
    private ShaEncryption shaEncryption;

    @InjectMocks
    private UrlServiceImpl urlService;

    @Test
    void shouldGenerateShortUrlForNewUrl() {
        String originalUrl = "https://example.com";
        when(urlRepository.findByOriginalUrl(originalUrl)).thenReturn(Optional.empty());
        when(shaEncryption.encryptString(originalUrl)).thenReturn("a1b2c3d4e5f6");
        when(urlRepository.existsByShortCode("a1b2c3d4e5")).thenReturn(false);
        when(urlRepository.save(any(UrlEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        String result = urlService.generateShortUrl(originalUrl);

        assertNotNull(result);
        verify(urlRepository).save(any(UrlEntity.class));
    }

    @Test
    void shouldReturnExistingShortUrlForDuplicate() {
        String originalUrl = "https://example.com";
        UrlEntity existingEntity = UrlEntity.builder()
                .id("123")
                .originalUrl(originalUrl)
                .shortCode("existingCode")
                .build();

        when(urlRepository.findByOriginalUrl(originalUrl)).thenReturn(Optional.of(existingEntity));

        String result = urlService.generateShortUrl(originalUrl);

        assertEquals("existingCode", result);
        verify(urlRepository, never()).save(any(UrlEntity.class));
    }

    @Test
    void shouldThrowExceptionForInvalidUrl() {
        String invalidUrl = "invalid-url";

        assertThrows(FunctionalError.class, () -> urlService.generateShortUrl(invalidUrl));
    }

    @Test
    void shouldGetOriginalUrl() {
        String shortCode = "abc123";
        String originalUrl = "https://example.com";
        UrlEntity entity = UrlEntity.builder()
                .originalUrl(originalUrl)
                .shortCode(shortCode)
                .build();

        when(urlRepository.findByShortCode(shortCode)).thenReturn(Optional.of(entity));

        String result = urlService.getOriginalUrl(shortCode);

        assertEquals(originalUrl, result);
    }

    @Test
    void shouldThrowExceptionWhenShortCodeNotFound() {
        String shortCode = "nonexistent";
        when(urlRepository.findByShortCode(shortCode)).thenReturn(Optional.empty());

        assertThrows(FunctionalError.class, () -> urlService.getOriginalUrl(shortCode));
    }
}
