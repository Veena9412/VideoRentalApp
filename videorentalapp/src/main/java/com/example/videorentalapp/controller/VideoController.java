package com.example.videorentalapp.controller;

import com.example.videorentalapp.dto.VideoDTO;
import com.example.videorentalapp.model.Video;
import com.example.videorentalapp.service.VideoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping
    public ResponseEntity<List<Video>> getVideos() {
        return ResponseEntity.ok(videoService.getAvailableVideos());
    }

    @PostMapping
    public ResponseEntity<Video> addVideo(@RequestBody VideoDTO dto) {
        return ResponseEntity.ok(videoService.addVideo(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Video> updateVideo(@PathVariable String id, @RequestBody VideoDTO dto) {
        return ResponseEntity.ok(videoService.updateVideo(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideo(@PathVariable String id) {
        videoService.deleteVideo(id);
        return ResponseEntity.noContent().build();
    }
}

