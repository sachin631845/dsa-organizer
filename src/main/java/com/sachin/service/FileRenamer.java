package com.sachin.service;

import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

public class FileRenamer {

    public static void renameJavaFile(Path folder)
            throws IOException {

        try (Stream<Path> files = Files.list(folder)) {

            Path javaFile = files
                    .filter(path -> path.toString().endsWith(".java"))
                    .findFirst()
                    .orElse(null);

            if (javaFile != null) {

                Path destination =
                        folder.resolve("Solution.java");

                Files.move(
                        javaFile,
                        destination,
                        StandardCopyOption.REPLACE_EXISTING);

                System.out.println("Renamed : Solution.java");

            }

        }

    }

}