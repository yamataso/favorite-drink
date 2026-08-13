package com.example.favorite_drink.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.favorite_drink.entity.SakeRecord;
import com.example.favorite_drink.repository.SakeRecordRepository;

@Service
public class SakeRecordService {
    private final SakeRecordRepository repository;

    public SakeRecordService(SakeRecordRepository repository) {
        this.repository = repository;
    }
    
    public List<SakeRecord> findAll() {
        return repository.findAll();
    }

    public SakeRecord save(SakeRecord sakeRecord) {
        return repository.save(sakeRecord);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}