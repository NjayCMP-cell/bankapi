package com.nelson.bankapi.repository;

import com.nelson.bankapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;



// TODO: this interface extends JpaRepository
// JpaRepository takes two types: the Entity class and the ID type
// Our entity is User and our ID is a String (UUID)
public interface UserRepository extends JpaRepository<User, String> {

    // TODO: declare a method that finds a User by their username
    // it should return an Optional<User> because the user may or may not exist
    // method name: findByUsername, parameter: String username
    Optional<User> findByUsername(String  username);
}
