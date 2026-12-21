package com.downloadsorter;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


// Creates one folder per file type (e.g. "0 - .exe") for the loose files in the folder.

public class FolderCreator {

    public static List<Path> createFolders(Path downloads) throws IOException {
        List<Path> created = new ArrayList<>(); // folders to be added

        try (DirectoryStream<Path> entries = Files.newDirectoryStream(downloads)) { //open folder to sort
            for (Path entry : entries) {
                if (!Files.isRegularFile(entry)) {
                    continue; // skip file if it's a folder
                }

                String fileName = entry.getFileName().toString();
                if (getExtension(fileName).isEmpty()) {
                    continue; // skip files with no extension
                }

                Path target = downloads.resolve(folderName(fileName)); // finds the folder for the file
                if (!Files.isDirectory(target)) {
                    Files.createDirectory(target);
                    created.add(target);
                }
            }
        }
        return created; // return the folder to be created
    }

    // Creates folder names
    public static String folderName(String fileName) {
        return "0 - ." + getExtension(fileName);
    }

    // Getter for the file type
    static String getExtension(String fileName) {
        int dot = fileName.lastIndexOf('.');
        if (dot <= 0 || dot == fileName.length() - 1) {
            return "";
        }
        return fileName.substring(dot + 1).toLowerCase();
    }
}
