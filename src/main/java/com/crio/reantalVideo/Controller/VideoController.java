package com.crio.reantalVideo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.crio.reantalVideo.Model.Video;
import com.crio.reantalVideo.Service.VideoService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/video")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @GetMapping("/")
    public List<Video> getAllVideo() { return videoService.getAllVideos(); }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/")
    public Video createVideo(@Valid @RequestBody Video video) { return videoService.createVideo(video); }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Video updateVideo(@PathVariable Long id, @RequestBody Video video) { return videoService.updateVideo(id, video); }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteVideo(@PathVariable Long id) { videoService.deleteVideo(id); }

    @GetMapping("/search")
    public Page<Video> search(@RequestParam(required = false) String q,
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size,
                              @RequestParam(defaultValue = "title") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return videoService.search(q, pageable);
    }
}
