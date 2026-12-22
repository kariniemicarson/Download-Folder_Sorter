package com.downloadsorter; //links all the java files together

import java.io.IOException;
import java.nio.file.Path;

// Runs through here

public class Main {
    public static void main(String[] args) throws IOException {
        Path downloads = Path.of(System.getProperty("user.home"), "Downloads"); // path to downloads folder

        FolderCreator.createFolders(downloads); // make the folders

        new FileOrganizer().organize(downloads); // organize the folders

        new FileOrganizer().cleaner(downloads); // clean up empty folders
    }
}
