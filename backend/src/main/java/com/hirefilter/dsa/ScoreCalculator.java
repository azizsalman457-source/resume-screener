package com.hirefilter.dsa;

import com.hirefilter.model.JobDescription;
import com.hirefilter.model.Resume;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Component
public class ScoreCalculator {

    public int calculate(Resume resume, JobDescription jd, Trie trie) {
        if (resume == null || jd == null || jd.getRequiredSkills() == null || jd.getRequiredSkills().isEmpty()) {
            return 0;
        }

        HashMap<String, Integer> frequency = buildFrequencyMap(resume, trie, jd.getRequiredSkills());
        int total = 0;
        int matched = 0;
        for (String skill : jd.getRequiredSkills()) {
            if (skill == null) continue;
            String normalized = normalizeSkill(skill);
            if (normalized.isEmpty()) continue;
            total++;
            if (frequency.getOrDefault(normalized, 0) > 0) matched++;
        }
        if (total == 0) return 0;
        return (int) Math.round((matched * 100.0) / total);
    }

    public List<String> getMatched(Resume resume, JobDescription jd, Trie trie) {
        List<String> matched = new ArrayList<>();
        if (resume == null || jd == null || jd.getRequiredSkills() == null) return matched;

        HashMap<String, Integer> frequency = buildFrequencyMap(resume, trie, jd.getRequiredSkills());
        for (String skill : jd.getRequiredSkills()) {
            if (skill == null) continue;
            String normalized = normalizeSkill(skill);
            if (normalized.isEmpty()) continue;
            if (frequency.getOrDefault(normalized, 0) > 0) {
                matched.add(normalized);
            }
        }
        return matched;
    }

    public List<String> getMissing(Resume resume, JobDescription jd, Trie trie) {
        List<String> missing = new ArrayList<>();
        if (resume == null || jd == null || jd.getRequiredSkills() == null) return missing;

        HashMap<String, Integer> frequency = buildFrequencyMap(resume, trie, jd.getRequiredSkills());
        for (String skill : jd.getRequiredSkills()) {
            if (skill == null) continue;
            String normalized = normalizeSkill(skill);
            if (normalized.isEmpty()) continue;
            if (frequency.getOrDefault(normalized, 0) <= 0) {
                missing.add(normalized);
            }
        }
        return missing;
    }

    private HashMap<String, Integer> buildFrequencyMap(Resume resume, Trie trie, List<String> requiredSkills) {
        HashMap<String, Integer> frequency = new HashMap<>();
        if (requiredSkills == null) return frequency;

        for (String skill : requiredSkills) {
            if (skill == null) continue;
            String normalized = normalizeSkill(skill);
            if (normalized.isEmpty()) continue;

            int count = 0;
            if (trie != null && trie.search(normalized)) {
                // For single-token skills, trie.search is sufficient.
                // For multi-token skills, we count each token match and require all tokens to exist.
                // We still store the frequency under the full normalized phrase.
                if (normalized.contains(" ")) {
                    String[] parts = normalized.split("\\s+");
                    boolean allTokensPresent = true;
                    int tokenMatches = 0;
                    for (String p : parts) {
                        String token = p.trim();
                        if (token.isEmpty()) continue;
                        if (trie.search(token)) tokenMatches++;
                        else allTokensPresent = false;
                    }
                    if (allTokensPresent && tokenMatches > 0) count = tokenMatches;
                } else {
                    count = 1;
                }
            } else if (trie != null && normalized.contains(" ")) {
                String[] parts = normalized.split("\\s+");
                boolean allTokensPresent = true;
                int tokenMatches = 0;
                for (String p : parts) {
                    String token = p.trim();
                    if (token.isEmpty()) continue;
                    if (trie.search(token)) tokenMatches++;
                    else allTokensPresent = false;
                }
                if (allTokensPresent && tokenMatches > 0) count = tokenMatches;
            }

            if (count > 0) {
                frequency.put(normalized, frequency.getOrDefault(normalized, 0) + count);
            } else {
                frequency.putIfAbsent(normalized, 0);
            }
        }

        // Bonus: if skill is a single token, try approximate frequency via prefix matches (e.g., "java" -> "java17" doesn't count).
        // We avoid false positives by requiring exact match via trie.search above; this block is conservative and only fills map keys.
        return frequency;
    }

    private String normalizeSkill(String skill) {
        String normalized = skill.trim().toLowerCase();
        normalized = normalized.replaceAll("[^a-z0-9\\s]+", " ").replaceAll("\\s+", " ").trim();
        return normalized;
    }
}

