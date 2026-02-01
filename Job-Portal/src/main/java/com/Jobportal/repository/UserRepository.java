package com.Jobportal.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.Jobportal.entity.User;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, Long> {
    public Optional<User> findByEmail(String email);
}
