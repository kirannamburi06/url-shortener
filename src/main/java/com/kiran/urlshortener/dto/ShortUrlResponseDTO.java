package com.kiran.urlshortener.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ShortUrlResponseDTO {

    private Long urlId;
    private String longUrl;
    private String shortUrl;

    private Long clicks;

    @JsonFormat(pattern = "dd:MM:yyyy hh:mm:ss a")
    private LocalDateTime createdAt;

}
