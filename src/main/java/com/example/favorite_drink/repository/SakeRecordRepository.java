package com.example.favorite_drink.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.favorite_drink.entity.SakeRecord;

@Repository
public interface SakeRecordRepository extends JpaRepository<SakeRecord, Long> {
}