package com.kiran.urlshortener.controller;

import com.kiran.urlshortener.dto.CreateShortUrlRequestDTO;
import com.kiran.urlshortener.dto.ShortUrlResponseDTO;
import com.kiran.urlshortener.service.UrlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService service) {
        this.urlService = service;
    }

    @PostMapping("/api/url")
    public ResponseEntity<ShortUrlResponseDTO> createShortUrl(@RequestBody CreateShortUrlRequestDTO requestDTO){

        ShortUrlResponseDTO responseDTO = urlService.createShortUrl(requestDTO);

        return ResponseEntity.status(200).body(responseDTO);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl){
        String longUrl = urlService.getLongUrl(shortUrl);

        return ResponseEntity.status(302).location(URI.create(longUrl)).build();
    }
}
