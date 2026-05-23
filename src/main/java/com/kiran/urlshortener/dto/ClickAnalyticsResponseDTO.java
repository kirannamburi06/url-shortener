package com.kiran.urlshortener.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClickAnalyticsResponseDTO {

    private Long totalClicks;
    private Long uniqueVisitors;

}
