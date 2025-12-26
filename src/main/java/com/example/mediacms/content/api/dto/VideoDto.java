package com.example.mediacms.content.api.dto;

public record VideoDto(
        Long id,
        String title,
        String url,
        Integer durationSeconds
) {}
