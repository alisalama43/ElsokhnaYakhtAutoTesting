package com.elsokhna.automation.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

public class FileCleaner {

    private FileCleaner() {
    }

    public static void cleanDirectory(String directoryPath) {
        Path path = Path.of(directoryPath);
        if (!Files.exists(path)) {
            LogUtil.debug("Directory does not exist, skipping cleanup: {}", directoryPath);
            return;
        }

        try (Stream<Path> walk = Files.walk(path)) {
            walk.sorted(Comparator.reverseOrder())
                    .filter(p -> !p.equals(path))
                    .map(Path::toFile)
                    .forEach(File::delete);
            LogUtil.info("Cleaned directory successfully: {}", directoryPath);
        } catch (IOException e) {
            LogUtil.error("Failed to clean directory: " + directoryPath, e);
        }
    }

    public static void deleteDirectory(String directoryPath) {
        Path path = Path.of(directoryPath);
        if (!Files.exists(path)) {
            return;
        }

        try (Stream<Path> walk = Files.walk(path)) {
            walk.sorted(Comparator.reverseOrder())
                    .map(Path::toFile)
                    .forEach(File::delete);
            LogUtil.info("Deleted directory successfully: {}", directoryPath);
        } catch (IOException e) {
            LogUtil.error("Failed to delete directory: " + directoryPath, e);
        }
    }

    public static void deleteFile(String filePath) {
        Path path = Path.of(filePath);
        try {
            if (Files.deleteIfExists(path)) {
                LogUtil.info("Deleted file successfully: {}", filePath);
            }
        } catch (IOException e) {
            LogUtil.error("Failed to delete file: " + filePath, e);
        }
    }
}