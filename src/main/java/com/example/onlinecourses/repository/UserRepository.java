package com.example.onlinecourses.repository;

import com.example.onlinecourses.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    // Declare this method so Spring Data can implement it automatically
User findByNameAndPassword(String name, String password);
}
