package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.User;  // Userクラスの場所に合わせてください

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByName(String name);
}
