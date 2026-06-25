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

    // get track by id
    public AudioTrack loadTrack(int trackNumber) throws IOException, UnsupportedAudioFileException {
        File[] files = getTracks();

        if (files.length == 0) {
            System.out.println("No audio files found.");
            return null;
        }

        if (trackNumber < 1 || trackNumber > files.length) {
            System.out.println("Invalid selection.");
            return null;
        }

        return new AudioTrack(
                files[trackNumber - 1],
                AudioSystem.getAudioInputStream(files[trackNumber - 1]),
                trackNumber);
    }

    // get track by user-input
    public int askTrackNumber(Scanner scanner) {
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
        currentTrackNumber = askTrackNumber(scanner);
        return currentTrackNumber != INVALID_TRACK_NUMBER;
    }

    public AudioTrack loadCurrentTrack()
            throws IOException, UnsupportedAudioFileException {

        return loadTrack(currentTrackNumber);
    }




}
