package com.projectzenith.controller;

import com.projectzenith.entity.Performance;
import com.projectzenith.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/performance")

public class PerformanceController {

    @Autowired
    private PerformanceService service;

    @PostMapping("/upload/{userId}")
    public ResponseEntity<Performance> upload(@PathVariable Long userId, @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(service.processVideo(userId, file));
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<List<Performance>> getLeaderboard() {
        return ResponseEntity.ok(service.getLeaderboard());
    }
}