package com.example.mediacms.content.api.dto;

import java.time.Instant;

public record ArticleDto(
        Long id,
        String title,
        String text,
        String author,
        Instant publishedAt
) {}
