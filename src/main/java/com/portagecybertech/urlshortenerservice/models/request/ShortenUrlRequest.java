package com.portagecybertech.urlshortenerservice.models.request;

import jakarta.validation.constraints.NotBlank;

public record ShortenUrlRequest(@NotBlank(message = "URL is required") String originalUrl) {
}
