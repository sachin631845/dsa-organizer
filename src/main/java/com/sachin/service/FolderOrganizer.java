package com.sachin.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FolderOrganizer {

    public static void createDestination(Path destination)
            throws IOException {

        if (!Files.exists(destination)) {

            Files.createDirectories(destination);

            System.out.println("Created : " + destination);

        } else {

            System.out.println("Already Exists : " + destination);

        }

    }

}