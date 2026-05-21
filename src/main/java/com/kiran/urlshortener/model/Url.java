package com.kiran.urlshortener.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@DynamicInsert
@Table(name = "url")
public class Url {

    @Id
    @Column(nullable = false, updatable = false)
    private Long urlId;

    @Column(nullable = false, updatable = false)
    private String longUrl;

    @Column(nullable = false, updatable = false, unique = true)
    private String shortUrl;

    private Long clicks = 0L;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(fetch = FetchType.LAZY)
    private List<ClickAnalytics> clickAnalytics = new ArrayList<>();

}
