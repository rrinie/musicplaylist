package org.spotifytoyt;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // This is our 'Digital Playlist' - an empty list waiting for songs
        List<Properties> myPlaylist = new ArrayList<>();

        try {
            // 1. Read the file (Relative path: looks in the project root folder)
            List<String> allLines = Files.readAllLines(Paths.get("songs.txt"));

            // 2. Loop through each line in the text file
            for (String line : allLines) {
                // Split 'Artist - Song' into two parts
                String[] parts = line.split(" - ");

                if (parts.length >= 2) {
                    // Create a new 'Properties' object using the data from the line
                    Properties song = new Properties(parts[1].trim(), parts[0].trim(), "Unknown", "0");

                    // Put that object into our list
                    myPlaylist.add(song);
                }
            }

            // 3. Prove it worked
            System.out.println("--- MIGRATION READY ---");
            for (Properties p : myPlaylist) {
                System.out.println("Ready to search YouTube for: " + p.getSearchQuery());
            }

        } catch (Exception e) {
            System.out.println("Error: Put 'songs.txt' in your main project folder!");
        }
    }
}