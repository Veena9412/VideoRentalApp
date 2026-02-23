package com.example.videorentalapp.service;

import com.example.videorentalapp.dto.VideoDTO;
import com.example.videorentalapp.model.Video;
import com.example.videorentalapp.repositories.VideoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {
    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public List<Video> getAvailableVideos() {
        return videoRepository.findByAvailableTrue();
    }

    public Video addVideo(VideoDTO dto) {
        Video video = new Video();
        video.setTitle(dto.getTitle());
        video.setDirector(dto.getDirector());
        video.setGenre(dto.getGenre());
        video.setAvailable(true);
        return videoRepository.save(video);
    }

    public Video updateVideo(String id, VideoDTO dto) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found"));
        video.setTitle(dto.getTitle());
        video.setDirector(dto.getDirector());
        video.setGenre(dto.getGenre());
        return videoRepository.save(video);
    }

    public void deleteVideo(String id) {
        videoRepository.deleteById(id);
    }
}

