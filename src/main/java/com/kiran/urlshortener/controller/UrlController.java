package com.kiran.urlshortener.controller;

import com.kiran.urlshortener.dto.CreateShortUrlRequestDTO;
import com.kiran.urlshortener.dto.ShortUrlResponseDTO;
import com.kiran.urlshortener.service.UrlService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService service) {
        this.urlService = service;
    }

    @PostMapping("/url")
    public ShortUrlResponseDTO createShortUrl(@RequestBody CreateShortUrlRequestDTO requestDTO){

        return urlService.createShortUrl(requestDTO);

    }
}
