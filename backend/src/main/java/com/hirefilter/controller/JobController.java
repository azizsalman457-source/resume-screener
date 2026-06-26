package com.hirefilter.controller;

import com.hirefilter.model.JobDescription;
import com.hirefilter.service.ScreeningService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/job")
@CrossOrigin(origins = "http://localhost:3000")
public class JobController {

    @Autowired
    private ScreeningService screeningService;

    @PostMapping("/create")
    public ResponseEntity<?> createJob(@Valid @RequestBody JobDescription jd) {
        try {
            return ResponseEntity.ok(screeningService.createJob(jd));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create job");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getJob(@PathVariable("id") Long id) {
        JobDescription jd = screeningService.getJob(id);
        if (jd == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job not found");
        return ResponseEntity.ok(jd);
    }
}

