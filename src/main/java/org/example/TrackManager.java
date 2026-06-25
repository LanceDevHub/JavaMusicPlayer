package org.example;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class TrackManager {
    private static final String FILE_FOLDER = "src/demoTracks";
    private static final int INVALID_TRACK_NUMBER = -1;
    private int currentTrackNumber = 1;

    private File[] getTracks() {
        File[] files = new File(FILE_FOLDER).listFiles();
        return files == null ? new File[0] : files;
    }

    // get track by user-input
    private int askTrackNumber(Scanner scanner) {
        File[] files = getTracks();

        if (files.length == 0) {
            System.out.println("No audio files found.");
            return TrackManager.INVALID_TRACK_NUMBER;
        }

        System.out.println("=========== AVAILABLE TRACKS ===========");
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ") " + files[i].getName());
        }

        System.out.print("Select track [1-" + files.length + "]: ");

        int trackNumber = getIntInput(scanner);

        if (trackNumber < 1 || trackNumber > files.length) {
            System.out.println("Invalid selection.");
            return TrackManager.INVALID_TRACK_NUMBER;

        }
        return trackNumber;

    }


    private int getIntInput(Scanner scanner) {

        while (true) {

            if (!scanner.hasNextInt()) {
                System.out.print("Please enter a number: ");
                scanner.nextLine(); // remove invalid input
                continue;
            }

            int value = scanner.nextInt(); // consume newline
            scanner.nextLine();

            return value;
        }
    }

    public void advanceToNextTrack() {
        File[] files = getTracks();

        if (currentTrackNumber == files.length) {
            currentTrackNumber = 1;
        } else {
            currentTrackNumber++;
        }
    }

    public boolean selectTrack(Scanner scanner) {
        int trackNumber = askTrackNumber(scanner);

        if (trackNumber == INVALID_TRACK_NUMBER) {
            return false;
        }

        currentTrackNumber = trackNumber;
        return true;
    }

    public AudioTrack loadCurrentTrack()
            throws IOException, UnsupportedAudioFileException {

        File[] files = getTracks();

        if (files.length == 0) {
            System.out.println("No audio files found.");
            return null;
        }

        if (currentTrackNumber < 1 || currentTrackNumber > files.length) {
            System.out.println("Invalid selection.");
            return null;
        }

        return new AudioTrack(
                files[currentTrackNumber - 1],
                AudioSystem.getAudioInputStream(files[currentTrackNumber - 1]),
                currentTrackNumber);
    }




}
