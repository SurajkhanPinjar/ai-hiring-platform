package com.aihiringplatform.resume.util;

public final class FileUtils {

    private FileUtils() {
    }

    public static String sanitizeFileName(String fileName) {

        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("Invalid file name");
        }

        return fileName
                .replace("..", "")
                .replace("/", "")
                .replace("\\", "")
                .trim();
    }

    public static boolean isPdfFile(String fileName) {

        return fileName != null
                && fileName.toLowerCase().endsWith(".pdf");
    }
}
