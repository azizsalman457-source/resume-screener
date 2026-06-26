package com.hirefilter.dsa;

import java.util.ArrayList;
import java.util.List;

public class Trie {
    private final TrieNode root;

    public Trie() {
        this.root = new TrieNode();
    }

    public void insert(String word) {
        if (word == null) return;
        String normalized = word.trim().toLowerCase();
        if (normalized.isEmpty()) return;

        TrieNode current = root;
        for (int i = 0; i < normalized.length(); i++) {
            char ch = normalized.charAt(i);
            current = current.children.computeIfAbsent(ch, k -> new TrieNode());
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        if (word == null) return false;
        String normalized = word.trim().toLowerCase();
        if (normalized.isEmpty()) return false;

        TrieNode current = root;
        for (int i = 0; i < normalized.length(); i++) {
            char ch = normalized.charAt(i);
            TrieNode next = current.children.get(ch);
            if (next == null) return false;
            current = next;
        }
        return current.isEndOfWord;
    }

    public List<String> getWordsWithPrefix(String prefix) {
        List<String> result = new ArrayList<>();
        if (prefix == null) return result;

        String normalized = prefix.trim().toLowerCase();
        TrieNode current = root;
        for (int i = 0; i < normalized.length(); i++) {
            char ch = normalized.charAt(i);
            TrieNode next = current.children.get(ch);
            if (next == null) return result;
            current = next;
        }

        StringBuilder sb = new StringBuilder(normalized);
        dfs(current, sb, result);
        return result;
    }

    public void insertText(String text) {
        if (text == null) return;
        String[] tokens = text.toLowerCase().split("[^a-z0-9]+");
        for (String token : tokens) {
            if (token != null) insert(token);
        }
    }

    private void dfs(TrieNode node, StringBuilder current, List<String> result) {
        if (node == null) return;
        if (node.isEndOfWord) result.add(current.toString());
        for (var entry : node.children.entrySet()) {
            current.append(entry.getKey());
            dfs(entry.getValue(), current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }
}

