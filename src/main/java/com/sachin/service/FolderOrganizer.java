package com.sachin.service;

import java.io.IOException;
import java.nio.file.*;

public class FolderOrganizer {

    public static void moveProblem(String sourceFolder,
                                   String destinationFolder)
            throws IOException {

        Path source = Paths.get(sourceFolder);

        Path destination = Paths.get(destinationFolder);

        Files.createDirectories(destination.getParent());

        Files.move(
                source,
                destination,
                StandardCopyOption.REPLACE_EXISTING
        );

        System.out.println("Moved Successfully!");
        System.out.println(destination);
    }

}