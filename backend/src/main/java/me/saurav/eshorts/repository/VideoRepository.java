package me.saurav.eshorts.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import me.saurav.eshorts.modal.Video;

public interface VideoRepository extends MongoRepository<Video, String> {
    
}
