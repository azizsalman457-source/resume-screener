package com.hirefilter.dsa;

import com.hirefilter.model.Candidate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

@Component
public class CandidateHeap {
    private final PriorityQueue<Candidate> heap;

    public CandidateHeap() {
        // Candidate implements Comparable with score desc (max-heap behavior via natural order).
        this.heap = new PriorityQueue<>();
    }

    public void insert(Candidate c) {
        if (c == null) return;
        heap.offer(c);
    }

    public Candidate poll() {
        return heap.poll();
    }

    public List<Candidate> getAllRanked() {
        List<Candidate> drained = new ArrayList<>();
        List<Candidate> buffer = new ArrayList<>();

        Candidate c;
        while ((c = heap.poll()) != null) {
            drained.add(c);
            buffer.add(c);
        }
        heap.addAll(buffer);
        return drained;
    }

    public List<Candidate> getTopN(int n) {
        if (n <= 0) return new ArrayList<>();
        List<Candidate> top = new ArrayList<>(Math.min(n, heap.size()));
        List<Candidate> buffer = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            Candidate c = heap.poll();
            if (c == null) break;
            top.add(c);
            buffer.add(c);
        }
        heap.addAll(buffer);
        return top;
    }

    public void clear() {
        heap.clear();
    }

    public int size() {
        return heap.size();
    }
}

