package com.example.mediacms.content.api.dto;

import java.util.List;

public record PodcastDto(
        Long id,
        String title,
        String audioUrl,
        List<PodcastEpisodeDto> episodes
) {}
