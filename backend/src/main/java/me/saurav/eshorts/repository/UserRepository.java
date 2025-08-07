package me.saurav.eshorts.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import me.saurav.eshorts.modal.UserModal;

public interface UserRepository extends MongoRepository<UserModal, String> {
    boolean existsByUseridAndVideoIdsContains(String userid, String videoId);
}
