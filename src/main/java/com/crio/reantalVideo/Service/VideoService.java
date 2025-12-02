package com.crio.reantalVideo.Service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.crio.reantalVideo.Model.Video;
import com.crio.reantalVideo.Repository.VideoRepository;

@Service
public class VideoService {

    @Autowired
    private VideoRepository videoRepository;

    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    public Video createVideo(Video video) {
        Objects.requireNonNull(video, "video must not be null");
        return videoRepository.save(video);
    }

    public Video updateVideo(Long id, Video videoDetails) {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(videoDetails, "videoDetails must not be null");

        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found for id: " + id));

        video.setTitle(videoDetails.getTitle());
        video.setDirector(videoDetails.getDirector());
        video.setGenre(videoDetails.getGenre());
        video.setAvailable(videoDetails.isAvailable());

        return videoRepository.save(video);
    }

    public void deleteVideo(Long id) {
        Objects.requireNonNull(id, "id must not be null");
        if (!videoRepository.existsById(id)) {
            throw new RuntimeException("Video not found for id: " + id);
        }
        videoRepository.deleteById(id);
    }

    public Page<Video> search(String q, Pageable pageable) {
        if (q == null || q.isBlank()) {
            return videoRepository.findAll(pageable);
        }
        return videoRepository.findByTitleContainingIgnoreCase(q, pageable);
    }
}
