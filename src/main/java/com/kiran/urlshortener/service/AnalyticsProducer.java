package com.kiran.urlshortener.service;

import com.kiran.urlshortener.dto.AnalyticsEventDTO;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsProducer {

    private final KafkaTemplate<String, AnalyticsEventDTO> kafkaTemplate;

    public AnalyticsProducer(KafkaTemplate<String, AnalyticsEventDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendAnalytics(AnalyticsEventDTO eventDTO){
        kafkaTemplate.send("analytics-topic", eventDTO);
    }
}
