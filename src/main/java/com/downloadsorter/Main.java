package com.downloadsorter;

/**
 * Entry point. TODO:
 *  - Ask which folder to organize (default: your Downloads folder)
 *  - Ask for PREVIEW or RUN mode
 *  - Build a MovePlan with FileOrganizer, then print it (preview) or execute it (run)
 *
 * AUTO MODE (used by run-daily.bat / Task Scheduler):
 *  - If args contains "--auto": skip ALL prompts, use the Downloads folder
 *    (System.getProperty("user.home") + "/Downloads"), build the plan and execute it.
 *  - Nobody is watching, so be safe:
 *      * never overwrite: if the target file exists, skip it (or add " (1)" to the name)
 *      * skip files still downloading: .crdownload, .part, .tmp, and files modified in the last 10 minutes
 *      * only move files directly in Downloads, never touch existing subfolders
 *      * append what was moved/skipped to a log file (e.g. Downloads/Sorted-log.txt)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Downloads Organizer - setup works!");
    }
}
