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

    private final SnowflakeGenerator snowflakeGenerator;
    private final UrlRepository urlRepository;
    private final UrlMapper urlMapper;
    private final ClickAnalyticsRepository clickAnalyticsRepository;
    private final AnalyticsProducer analyticsProducer;
    private final RedisService redisService;

    public UrlService(UrlRepository urlRepository, UrlMapper urlMapper, ClickAnalyticsRepository clickAnalyticsRepository, AnalyticsProducer analyticsProducer, RedisService redisService) {
        this.urlRepository = urlRepository;
        this.urlMapper = urlMapper;
        this.clickAnalyticsRepository = clickAnalyticsRepository;
        this.analyticsProducer = analyticsProducer;
        this.redisService = redisService;

        long MACHINE_ID = Long.parseLong(System.getenv("MACHINE_ID"));
        this.snowflakeGenerator = new SnowflakeGenerator(MACHINE_ID);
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
        url.setCreatedAt(LocalDateTime.now());

        urlRepository.save(url);

        return urlMapper.toDTO(url);
    }

    public String getLongUrl(String shortUrl,String ipAddress) {

        try{
            String longUrl = redisService.get(shortUrl);

            if(longUrl == null){
                Url url = urlRepository.findUrlByShortUrl(shortUrl);

                longUrl = url.getLongUrl();

                redisService.save(shortUrl, longUrl);
            }

            AnalyticsEventDTO event = new AnalyticsEventDTO();

            event.setShortUrl(shortUrl);
            event.setTimestamp(LocalDateTime.now());
            event.setIpAddress(ipAddress);

            analyticsProducer.sendAnalytics(event);

            return longUrl;
        }catch (RuntimeException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    public ClickAnalyticsResponseDTO getClickAnalytics(String shortUrl) {

        return clickAnalyticsRepository.clickAnalytics(shortUrl);

    }
}
