package com.hirefilter.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScreeningResult {
    private Long jobId;
    private List<Candidate> rankedCandidates;
    private int totalCandidates;
    private int shortlisted; // score >= 60
}

