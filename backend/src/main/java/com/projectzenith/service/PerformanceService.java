package com.projectzenith.service;

import com.projectzenith.entity.Performance;
import com.projectzenith.entity.User;
import com.projectzenith.repository.PerformanceRepository;
import com.projectzenith.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class PerformanceService {

    @Autowired
    private PerformanceRepository performanceRepository;
    
    @Autowired
    private UserRepository userRepository;

    // Video save karne ka folder
    private final String UPLOAD_DIR = "C:/ProjectZenith_Uploads/"; 

    // --- VIDEO UPLOAD & AI ANALYSIS LOGIC ---
    public Performance processVideo(Long userId, MultipartFile file) {
        try {
            // 1. Video File Computer me save karo
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);
            
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // 2. User dhoondo
            User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

            // 3. Python AI ko video bhejo analysis ke liye
            String aiUrl = "http://localhost:5000/analyze";
            RestTemplate restTemplate = new RestTemplate();
            
            Map<String, String> requestMap = new HashMap<>();
            requestMap.put("video_path", filePath.toString());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, String>> request = new HttpEntity<>(requestMap, headers);

            // Python se response lo (Score & Feedback)
            Map<String, Object> aiResponse = restTemplate.postForObject(aiUrl, request, Map.class);

            // 4. Result Database me save karo
            Performance perf = new Performance();
            perf.setUser(user);
            perf.setVideoPath(filePath.toString());
            perf.setSportCategory(user.getSport());
            perf.setUploadTime(LocalDateTime.now());
            
            if (aiResponse != null) {
                perf.setAiScore(Double.valueOf(aiResponse.get("score").toString()));
                perf.setFeedback(aiResponse.get("feedback").toString());
            }

            return performanceRepository.save(perf);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error processing video: " + e.getMessage());
        }
    }

    // --- NEW LEADERBOARD LOGIC (Sirf Highest Score Dikhega) ---
    public List<Performance> getLeaderboard() {
        // 1. Database se saare scores mangwao (Jo sabse zyada hai wo pehle aayega)
        List<Performance> allPerformances = performanceRepository.findAllByOrderByAiScoreDesc();
        
        // 2. Filter karo (Duplicate players hatao)
        List<Performance> uniqueLeaderboard = new ArrayList<>();
        Set<Long> addedUserIds = new HashSet<>();

        for (Performance p : allPerformances) {
            Long userId = p.getUser().getId();
            
            // Agar ye User list me pehle nahi aaya hai, toh add karo
            // (Kyunki list sorted hai, pehli baar me hi uska Best Score milega)
            if (!addedUserIds.contains(userId)) {
                uniqueLeaderboard.add(p);
                addedUserIds.add(userId);
            }
        }
        
        return uniqueLeaderboard;
    }
}