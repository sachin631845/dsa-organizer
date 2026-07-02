package com.sachin.service;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

public class DirectoryScanner {

    public static File getLatestProblemFolder(String leetCodeRepo) {

        File repo = new File(leetCodeRepo);

        File[] folders = repo.listFiles(file ->
                file.isDirectory()
                        && !file.getName().startsWith(".")
                        && file.getName().matches("\\d+-.+"));

        if (folders == null || folders.length == 0) {
            throw new RuntimeException("No LeetCode problem folders found.");
        }

        Arrays.sort(
                folders,
                Comparator.comparingLong(File::lastModified).reversed()
        );

        return folders[0];
    }
}