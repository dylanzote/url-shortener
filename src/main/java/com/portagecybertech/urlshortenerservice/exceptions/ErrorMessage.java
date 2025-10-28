package com.portagecybertech.urlshortenerservice.exceptions;

public record ErrorMessage(int StatusCode, String message) {
}
