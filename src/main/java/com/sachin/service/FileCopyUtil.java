package com.sachin.service;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class FileCopyUtil {

    public static void copyDirectory(Path source, Path destination)
            throws IOException {

        Files.walkFileTree(source,
                new SimpleFileVisitor<>() {

                    @Override
                    public FileVisitResult preVisitDirectory(
                            Path dir,
                            BasicFileAttributes attrs)
                            throws IOException {

                        Path target =
                                destination.resolve(
                                        source.relativize(dir));

                        Files.createDirectories(target);

                        return FileVisitResult.CONTINUE;
                    }

                    @Override
                    public FileVisitResult visitFile(
                            Path file,
                            BasicFileAttributes attrs)
                            throws IOException {

                        Path target =
                                destination.resolve(
                                        source.relativize(file));

                        Files.copy(
                                file,
                                target,
                                StandardCopyOption.REPLACE_EXISTING);

                        return FileVisitResult.CONTINUE;
                    }

                });

    }

}