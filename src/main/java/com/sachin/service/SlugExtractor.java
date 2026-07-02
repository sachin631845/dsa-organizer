package com.sachin.service;

public class SlugExtractor {

    public static String extract(String folderName) {

        int index = folderName.indexOf("-");

        if (index == -1) {
            throw new RuntimeException("Invalid folder name.");
        }

        return folderName.substring(index + 1);
    }
}