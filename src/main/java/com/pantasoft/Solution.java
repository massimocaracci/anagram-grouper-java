package com.pantasoft;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

class Solution {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java Solution <path-to-file>");
            System.exit(1);
        }

        Path input = Paths.get(args[0]);
        Map<String, List<String>> groups = new LinkedHashMap<>();

        try (BufferedReader br = Files.newBufferedReader(input, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                String word = line.trim();
                if (word.isEmpty()) {
                    continue; // skip empty lines
                }

                String sig = makeSignature(word);
                groups.computeIfAbsent(sig, k -> new ArrayList<>()).add(word);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            System.exit(1);
        }

        // Print each group on its own line, comma-separated
        StringBuilder sb = new StringBuilder();
        for (List<String> group : groups.values()) {
            sb.setLength(0);
            for (int i = 0; i < group.size(); i++) {
                if (i > 0) sb.append(',');
                sb.append(group.get(i));
            }
            System.out.println(sb);
        }
    }

    // Returns a "signature" for a word by sorting its characters
    private static String makeSignature(String word) {
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
