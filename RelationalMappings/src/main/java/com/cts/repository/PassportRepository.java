package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.entity.Passport;

public interface PassportRepository extends JpaRepository<Passport, Long> {
}
