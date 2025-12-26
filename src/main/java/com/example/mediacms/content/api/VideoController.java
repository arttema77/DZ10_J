package com.example.mediacms.content.api;

import com.example.mediacms.content.api.dto.VideoDto;
import com.example.mediacms.content.model.Video;
import com.example.mediacms.content.repo.VideoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/content/videos")
public class VideoController {
    private final VideoRepository repo;

    public VideoController(VideoRepository repo) { this.repo = repo; }

    @GetMapping
    public List<VideoDto> list() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public VideoDto get(@PathVariable Long id) {
        Video v = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return toDto(v);
    }

    @PostMapping
    public VideoDto create(@RequestBody VideoDto dto) {
        Video v = new Video();
        v.setTitle(dto.title());
        v.setUrl(dto.url());
        v.setDurationSeconds(dto.durationSeconds());
        return toDto(repo.save(v));
    }

    @PutMapping("/{id}")
    public VideoDto update(@PathVariable Long id, @RequestBody VideoDto dto) {
        Video v = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        v.setTitle(dto.title());
        v.setUrl(dto.url());
        v.setDurationSeconds(dto.durationSeconds());
        return toDto(repo.save(v));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        repo.deleteById(id);
    }

    private VideoDto toDto(Video v) {
        return new VideoDto(v.getId(), v.getTitle(), v.getUrl(), v.getDurationSeconds());
    }
}
