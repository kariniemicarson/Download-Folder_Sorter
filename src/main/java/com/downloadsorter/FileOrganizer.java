package com.downloadsorter;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Contains methods for the actual organization of the files

public class FileOrganizer {

    // Moves every loose file into it's folder based on marked destination
    public void organize(Path downloads) throws IOException {
        List<Path> files = new ArrayList<>();

        // data collection
        try (DirectoryStream<Path> entries = Files.newDirectoryStream(downloads)) {
            for (Path entry : entries) {
                if (!Files.isRegularFile(entry)) {
                    continue; // skip folders
                }
                if (FolderCreator.getExtension(entry.getFileName().toString()).isEmpty()) {
                    continue; // skip files with no extension
                }
                files.add(entry);
            }
        }

        // moving the files
        for (Path file : files) {
            moveFile(file, downloads);
        }
    }

    // Deletes every empty folder directly inside downloads
    public void cleaner(Path downloads) throws IOException {
        List<Path> emptyFolders = new ArrayList<>();

        // find the empty folders
        try (DirectoryStream<Path> entries = Files.newDirectoryStream(downloads)) {
            for (Path entry : entries) {
                if (Files.isDirectory(entry) && isEmpty(entry)) {
                    emptyFolders.add(entry);
                }
            }
        }

        // delete 
        for (Path folder : emptyFolders) {
            Files.delete(folder);
        }
    }

    // True if the folder is empty
    private boolean isEmpty(Path folder) throws IOException {
        try (DirectoryStream<Path> contents = Files.newDirectoryStream(folder)) {
            return !contents.iterator().hasNext();
        }
    }

    // Marks the destination for every loose file
    public Path moveFile(Path file, Path downloads) throws IOException {
        String fileName = file.getFileName().toString();
        Path folder = downloads.resolve(FolderCreator.folderName(fileName));
        Path destination = uniqueDestination(folder, fileName);
        return Files.move(file, destination); // returns where the file ended up
    }

    // Names files, numbering them for duped names
    private Path uniqueDestination(Path folder, String fileName) {
        Path destination = folder.resolve(fileName);
        if (!Files.exists(destination)) {
            return destination;
        }

        int dot = fileName.lastIndexOf('.');
        String base = fileName.substring(0, dot);
        String ext = fileName.substring(dot);

        int n = 1;
        while (Files.exists(destination)) { // loop for getting the new number for dupe file name
            destination = folder.resolve(base + " (" + n + ")" + ext);
            n++;
        }
        return destination;
    }
}
