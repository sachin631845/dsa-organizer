package com.sachin.service;

import com.sachin.api.TopicFetcher;
import com.sachin.model.Problem;
import com.sachin.model.ProblemInfo;
import com.sachin.util.Constants;
import com.sachin.util.TopicMapper;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class OrganizerService {

    public void organizeLatestProblem() throws Exception {

        File latestFolder =
                DirectoryScanner.getLatestProblemFolder(
                        Constants.LEETCODE_REPO);

        ProblemInfo info =
                ProblemInfoExtractor.extract(
                        latestFolder.getName());

        Problem problem =
                TopicFetcher.fetchProblem(
                        info.getSlug());

        String formattedFolderName =
                info.getNumber() + " "
                        + FolderNameFormatter.format(
                        info.getSlug());

        List<String> mappedTopics =
                TopicMapper.mapTopics(
                        problem.getTopics());

        Path source =
                Paths.get(
                        latestFolder.getAbsolutePath());

        for (String topic : mappedTopics) {

            Path destination =
                    Paths.get(
                            Constants.DSA_REPO,
                            topic,
                            formattedFolderName);

            FolderOrganizer.createDestination(
                    destination);

            FileCopyUtil.copyDirectory(
                    source,
                    destination);

            FileRenamer.renameJavaFile(destination);

            System.out.println(
                    "Copied to : " + topic);

        }

    }

}