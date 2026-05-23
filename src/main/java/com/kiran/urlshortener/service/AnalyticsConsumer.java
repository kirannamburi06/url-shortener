package com.kiran.urlshortener.service;

import com.kiran.urlshortener.dto.AnalyticsEventDTO;
import com.kiran.urlshortener.model.ClickAnalytics;
import com.kiran.urlshortener.repository.ClickAnalyticsRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsConsumer {

    private final ClickAnalyticsRepository clickAnalyticsRepository;

    public AnalyticsConsumer(ClickAnalyticsRepository clickAnalyticsRepository) {
        this.clickAnalyticsRepository = clickAnalyticsRepository;
    }

    @KafkaListener(topics = "analytics-topic", groupId = "analytics-group")
    public void consume(AnalyticsEventDTO eventDTO){

        ClickAnalytics analytics = new ClickAnalytics();

        analytics.setIpAddress(eventDTO.getIpAddress());
        analytics.setShortUrl(eventDTO.getShortUrl());
        analytics.setClickedAt(eventDTO.getTimestamp());

        clickAnalyticsRepository.save(analytics);

    }
}
