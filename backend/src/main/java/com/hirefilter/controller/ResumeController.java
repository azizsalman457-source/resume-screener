package com.hirefilter.controller;

import com.hirefilter.model.Resume;
import com.hirefilter.service.ScreeningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = "http://localhost:3000")
public class ResumeController {

    @Autowired
    private ScreeningService screeningService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadResume(@RequestBody Resume resume) {
        try {
            return ResponseEntity.ok(screeningService.uploadResume(resume));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload resume");
        }
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Resume>> getResumesForJob(@PathVariable("jobId") Long jobId) {
        return ResponseEntity.ok(screeningService.getResumesForJob(jobId));
    }
}

