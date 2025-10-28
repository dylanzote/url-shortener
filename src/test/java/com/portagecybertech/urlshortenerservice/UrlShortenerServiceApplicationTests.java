package com.portagecybertech.urlshortenerservice;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portagecybertech.urlshortenerservice.exceptions.FunctionalError;
import com.portagecybertech.urlshortenerservice.models.request.ShortenUrlRequest;
import com.portagecybertech.urlshortenerservice.service.UrlServiceImpl;
import lombok.SneakyThrows;;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.transaction.annotation.Transactional;


import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@AutoConfigureMockMvc
class UrlShortenerServiceApplicationTests {

	@Autowired
    private MockMvc mockMvc;

	@Autowired
    private ObjectMapper objectMapper;

	@Autowired
	private UrlServiceImpl urlServiceImpl;

	@Test
	@SneakyThrows
	void shortenUrlTest() {
		var shortenUrlRequest = new ShortenUrlRequest("https://www.example.com/very/long/url/path");

        var result = mockMvc.perform(MockMvcRequestBuilders.post("/api/url/shorten")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(shortenUrlRequest)))
                .andExpect(status().isOk())
				.andReturn();

		String shortUrl = objectMapper.readTree(result.getResponse().getContentAsString())
            .get("shortCode").asText();


		mockMvc.perform(MockMvcRequestBuilders.get("/api/url/".concat(shortUrl)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.originalUrl").value(shortenUrlRequest.originalUrl()));
	}

	@Test
    void identicalUrlsShouldReturnSameShortCode() {
        String url = "https://example.com";
        String shortCode1 = urlServiceImpl.shortenUrl(url);
        String shortCode2 = urlServiceImpl.shortenUrl(url);

        assertEquals(shortCode1, shortCode2, "Identical URLs should return same short code");

		String retrieved1 = urlServiceImpl.getOriginalUrl(shortCode1);
		String retrieved2 = urlServiceImpl.getOriginalUrl(shortCode2);

		assertEquals(url, retrieved1);
		assertEquals(url, retrieved2);
    }

	@Test
	@Transactional
	void shouldPersistUrlAcrossSessions() {
		String originalUrl = "https://zote.com";
		String shortCode = urlServiceImpl.shortenUrl(originalUrl);

		String retrievedUrl = urlServiceImpl.getOriginalUrl(shortCode);
		assertEquals(originalUrl, retrievedUrl);
	}

	@Test
	void shouldThrowExceptionForInvalidUrl() {
		assertThrows(FunctionalError.class,
				() -> urlServiceImpl.generateShortUrl("invalid-url"));
	}

	@Test
	void shouldThrowExceptionForNonExistentShortCode() {
		assertThrows(FunctionalError.class,
				() -> urlServiceImpl.getOriginalUrl("nonexistent"));
	}

	@Test
	void shortCodeShouldNotExceed10Characters() {
		String url = "https://very-long-url.com/with/many/parameters";
		String shortCode = urlServiceImpl.shortenUrl(url);

		assertTrue(shortCode.length() <= 10, "Short code should not exceed 10 characters");
	}

	@Test
	void shouldHandleSpecialCharactersInUrl() {
		String url = "https://example.com/path?param=value&other=émojî";
		assertDoesNotThrow(() -> urlServiceImpl.shortenUrl(url));
	}

}
