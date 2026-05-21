package com.kiran.urlshortener.controller;

import com.kiran.urlshortener.dto.ClickAnalyticsResponseDTO;
import com.kiran.urlshortener.dto.CreateShortUrlRequestDTO;
import com.kiran.urlshortener.dto.ShortUrlResponseDTO;
import com.kiran.urlshortener.service.UrlService;
import jakarta.servlet.http.HttpServletRequest;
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
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl,
                                         HttpServletRequest request){

        String ipAddress = request.getRemoteAddr();

        String longUrl = urlService.getLongUrl(shortUrl, ipAddress);

        return ResponseEntity.status(302).location(URI.create(longUrl)).build();
    }

    @GetMapping("/{shortUrl}/analytics")
    public ResponseEntity<ClickAnalyticsResponseDTO> getClickAnalytics(@PathVariable String shortUrl){

        ClickAnalyticsResponseDTO responseDTO = urlService.getClickAnalytics(shortUrl);

        return ResponseEntity.status(200).body(responseDTO);

    }

}
