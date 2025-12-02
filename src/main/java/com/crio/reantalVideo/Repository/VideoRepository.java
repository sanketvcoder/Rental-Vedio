package com.crio.reantalVideo.Repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.crio.reantalVideo.Model.Video;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByTitleContainingIgnoreCase(String title);
    Page<Video> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<Video> findByDirectorContainingIgnoreCase(String director, Pageable pageable);
    Page<Video> findByGenreContainingIgnoreCase(String genre, Pageable pageable);
}
