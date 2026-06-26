package com.hirefilter.service;

import com.hirefilter.dsa.CandidateHeap;
import com.hirefilter.dsa.ScoreCalculator;
import com.hirefilter.dsa.Trie;
import com.hirefilter.model.Candidate;
import com.hirefilter.model.JobDescription;
import com.hirefilter.model.Resume;
import com.hirefilter.model.ScreeningResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ScreeningService {

    @Autowired
    private ScoreCalculator scoreCalculator;

    @Autowired
    private CandidateHeap candidateHeap;

    private final HashMap<Long, JobDescription> jobStore = new HashMap<>();
    private final HashMap<Long, List<Resume>> resumeStore = new HashMap<>();
    private final AtomicLong jobIdCounter = new AtomicLong(1000);
    private final AtomicLong resumeIdCounter = new AtomicLong(5000);

    public JobDescription createJob(JobDescription jd) {
        if (jd == null) throw new IllegalArgumentException("Job description is required");
        long id = jobIdCounter.incrementAndGet();
        jd.setId(id);
        if (jd.getRequiredSkills() == null) jd.setRequiredSkills(new ArrayList<>());
        jobStore.put(id, jd);
        resumeStore.putIfAbsent(id, new ArrayList<>());
        return jd;
    }

    public JobDescription getJob(Long id) {
        if (id == null) return null;
        return jobStore.get(id);
    }

    public Resume uploadResume(Resume resume) {
        if (resume == null) throw new IllegalArgumentException("Resume is required");
        if (resume.getJobId() == null) throw new IllegalArgumentException("jobId is required");
        if (!jobStore.containsKey(resume.getJobId())) {
            throw new IllegalArgumentException("Job not found: " + resume.getJobId());
        }
        long id = resumeIdCounter.incrementAndGet();
        resume.setId(id);
        resumeStore.putIfAbsent(resume.getJobId(), new ArrayList<>());
        resumeStore.get(resume.getJobId()).add(resume);
        return resume;
    }

    public List<Resume> getResumesForJob(Long jobId) {
        if (jobId == null) return Collections.emptyList();
        return new ArrayList<>(resumeStore.getOrDefault(jobId, Collections.emptyList()));
    }

    public ScreeningResult screenJob(Long jobId) {
        if (jobId == null) throw new IllegalArgumentException("jobId is required");
        JobDescription jd = jobStore.get(jobId);
        if (jd == null) throw new IllegalArgumentException("Job not found: " + jobId);

        List<Resume> resumes = resumeStore.getOrDefault(jobId, Collections.emptyList());
        candidateHeap.clear();

        for (Resume r : resumes) {
            Trie trie = new Trie();
            trie.insertText(r.getResumeText() == null ? "" : r.getResumeText());

            int score = scoreCalculator.calculate(r, jd, trie);
            List<String> matched = scoreCalculator.getMatched(r, jd, trie);
            List<String> missing = scoreCalculator.getMissing(r, jd, trie);

            Candidate candidate = new Candidate(
                    r.getCandidateName() == null ? "Unknown" : r.getCandidateName().trim(),
                    score,
                    matched,
                    missing
            );
            candidateHeap.insert(candidate);
        }

        List<Candidate> ranked = candidateHeap.getAllRanked();
        int shortlisted = 0;
        for (Candidate c : ranked) {
            if (c != null && c.getScore() >= 60) shortlisted++;
        }

        return new ScreeningResult(jobId, ranked, ranked.size(), shortlisted);
    }

    public List<Candidate> getTopCandidates(Long jobId, int n) {
        ScreeningResult result = screenJob(jobId);
        if (result.getRankedCandidates() == null) return Collections.emptyList();
        List<Candidate> ranked = result.getRankedCandidates();
        return new ArrayList<>(ranked.subList(0, Math.min(n, ranked.size())));
    }

    public Candidate getCandidateReport(Long jobId, String candidateName) {
        if (candidateName == null) throw new IllegalArgumentException("candidateName is required");
        ScreeningResult result = screenJob(jobId);
        String target = candidateName.trim().toLowerCase(Locale.ROOT);
        for (Candidate c : result.getRankedCandidates()) {
            if (c == null || c.getName() == null) continue;
            if (c.getName().trim().toLowerCase(Locale.ROOT).equals(target)) return c;
        }
        return null;
    }
}

