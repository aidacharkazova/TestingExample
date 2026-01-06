package com.example.testingexample.repository;

import com.example.testingexample.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
}