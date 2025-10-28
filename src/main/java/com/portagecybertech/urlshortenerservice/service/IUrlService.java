package com.portagecybertech.urlshortenerservice.service;


public interface IUrlService {
    String generateShortUrl(String originalUrl);

    String getOriginalUrl(String shortCode);
}
