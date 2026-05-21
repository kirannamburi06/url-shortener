package com.kiran.urlshortener.dto;

import com.kiran.urlshortener.model.Url;
import org.springframework.stereotype.Component;

@Component
public class UrlMapper {

    public  ShortUrlResponseDTO toDTO(Url url){
        ShortUrlResponseDTO responseDTO = new ShortUrlResponseDTO();

        responseDTO.setUrlId(url.getUrlId());
        responseDTO.setLongUrl(url.getLongUrl());
        responseDTO.setClicks(url.getClicks());
        responseDTO.setShortUrl(url.getShortUrl());
        responseDTO.setCreatedAt(url.getCreatedAt());

        return responseDTO;
    }

}
