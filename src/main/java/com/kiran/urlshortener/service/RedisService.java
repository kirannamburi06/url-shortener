package com.kiran.urlshortener.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {

    private final RedisTemplate<String, String> redisTemplate;

    public RedisService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void save(String shortUrl, String longUrl){
        redisTemplate.opsForValue().set(shortUrl, longUrl);
    }

    public String get(String shortUrl){
        return redisTemplate.opsForValue().get(shortUrl);
    }
}
