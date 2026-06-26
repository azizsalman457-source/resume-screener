package com.hirefilter.controller;

import com.hirefilter.model.Candidate;
import com.hirefilter.model.ScreeningResult;
import com.hirefilter.service.ScreeningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class ScreeningController {

    @Autowired
    private ScreeningService screeningService;

    @GetMapping("/screen/{jobId}")
    public ResponseEntity<?> screenJob(@PathVariable("jobId") Long jobId) {
        try {
            ScreeningResult result = screeningService.screenJob(jobId);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to screen candidates");
        }
    }

    @GetMapping("/candidates/top/{jobId}")
    public ResponseEntity<?> getTopCandidates(@PathVariable("jobId") Long jobId) {
        try {
            List<Candidate> top = screeningService.getTopCandidates(jobId, 5);
            return ResponseEntity.ok(top);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to get top candidates");
        }
    }

    @GetMapping("/candidate/report/{jobId}/{candidateName}")
    public ResponseEntity<?> getCandidateReport(@PathVariable("jobId") Long jobId,
                                                @PathVariable("candidateName") String candidateName) {
        try {
            Candidate c = screeningService.getCandidateReport(jobId, candidateName);
            if (c == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Candidate not found");
            return ResponseEntity.ok(c);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to get candidate report");
        }
    }
}

