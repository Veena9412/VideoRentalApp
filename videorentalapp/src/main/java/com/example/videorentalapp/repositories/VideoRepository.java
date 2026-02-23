package com.example.videorentalapp.repositories;



import com.example.videorentalapp.model.Video;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface VideoRepository extends MongoRepository<Video, String> {
    List<Video> findByAvailableTrue();
}

