package com.kiran.urlshortener.service;

import com.kiran.urlshortener.dto.*;
import com.kiran.urlshortener.model.ClickAnalytics;
import com.kiran.urlshortener.model.Url;
import com.kiran.urlshortener.repository.ClickAnalyticsRepository;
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
    private final ClickAnalyticsRepository clickAnalyticsRepository;
    private final AnalyticsProducer analyticsProducer;

    public UrlService(UrlRepository urlRepository, UrlMapper urlMapper, ClickAnalyticsRepository clickAnalyticsRepository, AnalyticsProducer analyticsProducer) {
        this.urlRepository = urlRepository;
        this.urlMapper = urlMapper;
        this.clickAnalyticsRepository = clickAnalyticsRepository;
        this.analyticsProducer = analyticsProducer;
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

    public String getLongUrl(String shortUrl,String ipAddress) {

        try{
            Url url = urlRepository.findUrlByShortUrl(shortUrl);

            url.setClicks(url.getClicks() + 1);

            AnalyticsEventDTO event = new AnalyticsEventDTO();

            event.setShortUrl(shortUrl);
            event.setTimestamp(LocalDateTime.now());
            event.setIpAddress(ipAddress);

            analyticsProducer.sendAnalytics(event);

            return url.getLongUrl();
        }catch (RuntimeException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    public ClickAnalyticsResponseDTO getClickAnalytics(String shortUrl) {

        return clickAnalyticsRepository.clickAnalytics(shortUrl);

    }
}
