package com.kiran.urlshortener.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsEventDTO {

    private String shortUrl;
    private String ipAddress;
    private LocalDateTime timestamp;

}
