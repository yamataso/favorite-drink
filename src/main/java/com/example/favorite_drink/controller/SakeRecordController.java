package com.example.favorite_drink.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.favorite_drink.entity.SakeRecord;
import com.example.favorite_drink.service.SakeRecordService;

@RestController
@RequestMapping("/api/sakes")
@CrossOrigin(origins = "*")
public class SakeRecordController {
    private final SakeRecordService service;

    public SakeRecordController(SakeRecordService service) {
        this.service = service;
    }
    @GetMapping
    public List getAllSakes() {
        return service.findAll();
    }
    @PostMapping
    public SakeRecord createSake(@RequestBody SakeRecord sakeRecord) {
        return service.save(sakeRecord);
    }
    @DeleteMapping("/{id}")
    public void deleteSake(@PathVariable Long id) {
        service.deleteById(id);
    }
}