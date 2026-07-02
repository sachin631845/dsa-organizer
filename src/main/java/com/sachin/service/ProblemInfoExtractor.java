package com.sachin.service;

import com.sachin.model.ProblemInfo;

public class ProblemInfoExtractor {

    public static ProblemInfo extract(String folderName) {

        int index = folderName.indexOf("-");

        if (index == -1) {
            throw new RuntimeException("Invalid LeetCode folder.");
        }

        String number = folderName.substring(0, index);
        String slug = folderName.substring(index + 1);

        return new ProblemInfo(number, slug);
    }
}