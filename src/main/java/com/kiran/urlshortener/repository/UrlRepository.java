package com.kiran.urlshortener.repository;

import com.kiran.urlshortener.model.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UrlRepository extends JpaRepository<Url, Long> {

    Url findUrlByLongUrl(String longUrl);
    Url findUrlByShortUrl(String shortUrl);
}
