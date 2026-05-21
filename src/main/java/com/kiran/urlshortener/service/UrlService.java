package com.kiran.urlshortener.service;

import com.kiran.urlshortener.dto.CreateShortUrlRequestDTO;
import com.kiran.urlshortener.dto.ShortUrlResponseDTO;
import com.kiran.urlshortener.dto.UrlMapper;
import com.kiran.urlshortener.model.Url;
import com.kiran.urlshortener.repository.UrlRepository;
import com.kiran.urlshortener.util.Base62Encoder;
import com.kiran.urlshortener.util.SnowflakeGenerator;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UrlService {

    private final SnowflakeGenerator snowflakeGenerator = new SnowflakeGenerator(1);
    private final UrlRepository urlRepository;
    private final UrlMapper urlMapper;

    public UrlService(UrlRepository urlRepository, UrlMapper urlMapper) {
        this.urlRepository = urlRepository;
        this.urlMapper = urlMapper;
    }

    public ShortUrlResponseDTO createShortUrl(CreateShortUrlRequestDTO requestDTO) {

        String longUrl = requestDTO.getLongUrl();

        Url existingUrl = urlRepository.findUrlByLongUrl(longUrl);
        if(existingUrl != null){
            return urlMapper.toDTO(existingUrl);
        }

        long id = snowflakeGenerator.generateId();
        String shortCode = Base62Encoder.encode(id);

        Url url = new Url();
        url.setUrlId(id);
        url.setLongUrl(longUrl);
        url.setShortUrl(shortCode);
        url.setClicks(0L);
        url.setCreatedAt(LocalDateTime.now());

        urlRepository.save(url);

        return urlMapper.toDTO(url);
    }

    public String getLongUrl(String shortUrl) {

        try{
            Url url = urlRepository.findUrlByShortUrl(shortUrl);

            url.setClicks(url.getClicks() + 1);

            return url.getLongUrl();
        }catch (RuntimeException e){
            throw new RuntimeException("Long url not found");
        }
    }
}
