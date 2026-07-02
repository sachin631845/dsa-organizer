package com.sachin;

import com.sachin.api.TopicFetcher;
import com.sachin.model.Problem;
import com.sachin.service.DirectoryScanner;
import com.sachin.service.FolderNameFormatter;
import com.sachin.service.SlugExtractor;
import com.sachin.util.Constants;

import java.io.File;

public class Main {

    public static void main(String[] args) throws Exception {

        File latest =
                DirectoryScanner.getLatestProblemFolder(
                        Constants.LEETCODE_REPO);

        String slug =
                SlugExtractor.extract(latest.getName());

        Problem problem =
                TopicFetcher.fetchProblem(slug);

        String folderName =
                FolderNameFormatter.format(slug);

        System.out.println("--------------------------------");
        System.out.println("Folder      : " + latest.getName());
        System.out.println("Slug        : " + slug);
        System.out.println("Title       : " + problem.getTitle());
        System.out.println("Difficulty  : " + problem.getDifficulty());
        System.out.println("Topic       : " + problem.getPrimaryTopic());
        System.out.println("Folder Name : " + folderName);
        System.out.println("--------------------------------");

    }
}