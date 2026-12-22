package com.Time.Tabulator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);
}