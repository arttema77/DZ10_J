package com.example.mediacms.content.repo;

import com.example.mediacms.content.model.Podcast;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PodcastRepository extends JpaRepository<Podcast, Long> {}
