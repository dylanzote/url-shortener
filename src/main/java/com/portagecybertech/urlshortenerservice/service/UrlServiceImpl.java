package com.portagecybertech.urlshortenerservice.service;

import com.portagecybertech.urlshortenerservice.encryption.ShaEncryption;
import com.portagecybertech.urlshortenerservice.exceptions.FunctionalError;
import com.portagecybertech.urlshortenerservice.models.entity.UrlEntity;
import com.portagecybertech.urlshortenerservice.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.validator.routines.UrlValidator;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UrlServiceImpl implements IUrlService {

    private final UrlRepository urlRepository;

    private final ShaEncryption shaEncryption;

    @Override
    public String generateShortUrl(String originalUrl) {
        if (!validateUrl(originalUrl)) {
            log.info("invalid URL");
            throw new FunctionalError("Invalid URL please enter a valid URL");
        }
        log.info("URL validated");
        return shortenUrl(originalUrl);
    }

    @Override
    public String getOriginalUrl(String shortCode) {
        log.info("getting original url from shortCode");
        var urlEntity = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new FunctionalError("URL not found"));
        return urlEntity.getOriginalUrl();
    }


    public String shortenUrl(String originalUrl) {
        return urlRepository.findByOriginalUrl(originalUrl)
                .map(UrlEntity::getShortCode)
                .orElseGet(() -> {
                    log.info("generating new shortCode");
                    var hash = generateUniqueShortCode(originalUrl).substring(0, 10);
                    urlRepository.save(UrlEntity.buildUrlEntity(originalUrl, hash));
                    return hash;
                });
    }
    private boolean validateUrl(String url) {
        var validator = new UrlValidator();
        return validator.isValid(url);
    }

    private String generateUniqueShortCode(String originalUrl) {
        String hash = shaEncryption.encryptString(originalUrl).substring(0, 10);
        if (urlRepository.existsByShortCode(hash)) {
            throw new FunctionalError("Unable to generate unique short code");
        }

        return hash;
   }

}
