package com.iAcademy.Repositories;

import com.iAcademy.Document.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends MongoRepository<User,String> {

    List<User> findByNameContainingIgnoreCase(String name);


    Optional<User> findByEmail(String username);

    boolean existsByEmail(String email);
}
