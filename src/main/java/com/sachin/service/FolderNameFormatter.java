package com.sachin.service;

public class FolderNameFormatter {

    public static String format(String slug) {

        String[] words = slug.split("-");

        StringBuilder folderName = new StringBuilder();

        for (String word : words) {

            if (word.isEmpty()) {
                continue;
            }

            folderName.append(
                    Character.toUpperCase(word.charAt(0))
            );

            if (word.length() > 1) {
                folderName.append(word.substring(1));
            }
        }

        return folderName.toString();
    }
}