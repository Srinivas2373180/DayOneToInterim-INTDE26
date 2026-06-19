package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.model.UserDetails;

public interface UserRepository extends JpaRepository<UserDetails, Long> {

boolean existsByEmail(String email);
}
