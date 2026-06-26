package com.hirefilter.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Candidate implements Comparable<Candidate> {
    private String name;
    private int score;
    private List<String> matchedSkills;
    private List<String> missingSkills;

    @Override
    public int compareTo(Candidate other) {
        if (other == null) return -1;
        int scoreCmp = Integer.compare(other.score, this.score); // desc
        if (scoreCmp != 0) return scoreCmp;
        if (this.name == null && other.name == null) return 0;
        if (this.name == null) return 1;
        if (other.name == null) return -1;
        return this.name.compareToIgnoreCase(other.name);
    }

    public static Candidate empty(String name) {
        return new Candidate(name, 0, new ArrayList<>(), new ArrayList<>());
    }
}

