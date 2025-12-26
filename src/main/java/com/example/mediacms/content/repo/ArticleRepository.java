package com.example.mediacms.content.repo;

import com.example.mediacms.content.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {}
