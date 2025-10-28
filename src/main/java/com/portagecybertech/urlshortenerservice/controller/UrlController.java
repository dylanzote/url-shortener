package com.portagecybertech.urlshortenerservice.controller;

import com.portagecybertech.urlshortenerservice.models.response.GetOriginalUrlResponse;
import com.portagecybertech.urlshortenerservice.models.request.ShortenUrlRequest;
import com.portagecybertech.urlshortenerservice.models.response.ShortenUrlResponse;
import com.portagecybertech.urlshortenerservice.service.IUrlService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/url")
@Validated
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Url shortening API")
public class UrlController {

    private final IUrlService urlService;

    @Value("${base.url}")
    private String baseUrl;

    @Operation(summary = "Shorten a URL")
    @PostMapping("/shorten")
    public ResponseEntity<ShortenUrlResponse> shortenUrl(@Valid @RequestBody ShortenUrlRequest shortenUrlRequest) {
        log.info("incoming shorten url request with request {}", shortenUrlRequest);
        var generatedUrl = urlService.generateShortUrl(shortenUrlRequest.originalUrl());
        var shortUrl = baseUrl + generatedUrl;
        return ResponseEntity.ok(new ShortenUrlResponse(shortUrl, generatedUrl));
    }

    @Operation(summary = "get original URL from short Code")
    @GetMapping("/{shortCode}")
    public ResponseEntity<GetOriginalUrlResponse> getOriginalUrl(@PathVariable String shortCode) {
        log.info("incoming get original request with request {}", shortCode);
        return ResponseEntity.ok(new GetOriginalUrlResponse(urlService.getOriginalUrl(shortCode)));
    }

}
