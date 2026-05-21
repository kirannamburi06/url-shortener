package com.kiran.urlshortener.repository;

import com.kiran.urlshortener.dto.ClickAnalyticsResponseDTO;
import com.kiran.urlshortener.model.ClickAnalytics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClickAnalyticsRepository extends JpaRepository<ClickAnalytics, Long> {

    @Query("""
        select new com.kiran.urlshortener.dto.ClickAnalyticsResponseDTO(
            count(c),
            count(distinct c.ipAddress)
        ) from ClickAnalytics c
        where c.shortUrl = :shortUrl
""")
    ClickAnalyticsResponseDTO clickAnalytics(String shortUrl);
}
