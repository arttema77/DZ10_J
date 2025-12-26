package com.example.mediacms.content.api;

import com.example.mediacms.content.api.dto.PodcastDto;
import com.example.mediacms.content.api.dto.PodcastEpisodeDto;
import com.example.mediacms.content.model.Podcast;
import com.example.mediacms.content.model.PodcastEpisode;
import com.example.mediacms.content.repo.PodcastRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/content/podcasts")
public class PodcastController {
    private final PodcastRepository repo;

    public PodcastController(PodcastRepository repo) { this.repo = repo; }

    @GetMapping
    public List<PodcastDto> list() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public PodcastDto get(@PathVariable Long id) {
        Podcast p = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return toDto(p);
    }

    @PostMapping
    public PodcastDto create(@RequestBody PodcastDto dto) {
        Podcast p = new Podcast();
        p.setTitle(dto.title());
        p.setAudioUrl(dto.audioUrl());
        p.setEpisodes(mapEpisodes(dto, p));
        return toDto(repo.save(p));
    }

    @PutMapping("/{id}")
    public PodcastDto update(@PathVariable Long id, @RequestBody PodcastDto dto) {
        Podcast p = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        p.setTitle(dto.title());
        p.setAudioUrl(dto.audioUrl());

        // перезапишем эпизоды целиком (для ДЗ ок)
        p.getEpisodes().clear();
        p.getEpisodes().addAll(mapEpisodes(dto, p));

        return toDto(repo.save(p));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        repo.deleteById(id);
    }

    private List<PodcastEpisode> mapEpisodes(PodcastDto dto, Podcast p) {
        List<PodcastEpisode> res = new ArrayList<>();
        if (dto.episodes() == null) return res;
        for (PodcastEpisodeDto e : dto.episodes()) {
            PodcastEpisode pe = new PodcastEpisode();
            pe.setPodcast(p);
            pe.setEpisodeNumber(e.episodeNumber());
            pe.setTitle(e.title());
            res.add(pe);
        }
        return res;
    }

    private PodcastDto toDto(Podcast p) {
        List<PodcastEpisodeDto> eps = p.getEpisodes().stream()
                .map(e -> new PodcastEpisodeDto(e.getEpisodeNumber(), e.getTitle()))
                .toList();
        return new PodcastDto(p.getId(), p.getTitle(), p.getAudioUrl(), eps);
    }
}
