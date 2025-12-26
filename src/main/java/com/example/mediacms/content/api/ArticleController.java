package com.example.mediacms.content.api;

import com.example.mediacms.content.api.dto.ArticleDto;
import com.example.mediacms.content.model.Article;
import com.example.mediacms.content.repo.ArticleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/content/articles")
public class ArticleController {
    private final ArticleRepository repo;

    public ArticleController(ArticleRepository repo) { this.repo = repo; }

    @GetMapping
    public List<ArticleDto> list() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public ArticleDto get(@PathVariable Long id) {
        Article a = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return toDto(a);
    }

    @PostMapping
    public ArticleDto create(@RequestBody ArticleDto dto) {
        Article a = new Article();
        a.setTitle(dto.title());
        a.setText(dto.text());
        a.setAuthor(dto.author());
        a.setPublishedAt(dto.publishedAt());
        return toDto(repo.save(a));
    }

    @PutMapping("/{id}")
    public ArticleDto update(@PathVariable Long id, @RequestBody ArticleDto dto) {
        Article a = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        a.setTitle(dto.title());
        a.setText(dto.text());
        a.setAuthor(dto.author());
        a.setPublishedAt(dto.publishedAt());
        return toDto(repo.save(a));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        repo.deleteById(id);
    }

    private ArticleDto toDto(Article a) {
        return new ArticleDto(a.getId(), a.getTitle(), a.getText(), a.getAuthor(), a.getPublishedAt());
    }
}
