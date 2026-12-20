package com.downloadsorter; //links all the java files together

import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path downloads = Path.of(System.getProperty("user.home"), "Downloads"); // path to downloads folder
    }
}
