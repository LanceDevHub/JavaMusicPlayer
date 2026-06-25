package org.example;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;


/**
 * Manages available audio tracks and keeps track
 * of the currently selected track.
 */
public class TrackManager {
    // Folder containing all playable audio files.
    private static final String FILE_FOLDER = "src/demoTracks";

    private static final int INVALID_TRACK_NUMBER = -1;

    // Index of the currently selected track.
    private int currentTrackNumber = 1;


    /**
     * Returns all audio files found in the music folder.
     */
    private File[] getTracks() {
        File[] files = new File(FILE_FOLDER).listFiles();
        return files == null ? new File[0] : files;
    }

    /**
     * Displays all available tracks and asks the user
     * to choose one.
     *
     * @return the selected track number or INVALID_TRACK_NUMBER
     *         if the selection is invalid
     */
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

    /**
     * Repeatedly prompts until the user enters a valid integer.
     */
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

    /**
     * Advances to the next track.
     * Wraps around to the first track after the last one.
     */
    public void advanceToNextTrack() {
        File[] files = getTracks();

        if (files.length == 0) {
            return;
        }

        if (currentTrackNumber == files.length) {
            currentTrackNumber = 1;
        } else {
            currentTrackNumber++;
        }
    }

    /**
     * Prompts the user to select a track and updates the
     * current selection if the input is valid.
     */
    public boolean selectTrack(Scanner scanner) {
        int trackNumber = askTrackNumber(scanner);

        if (trackNumber == INVALID_TRACK_NUMBER) {
            return false;
        }

        currentTrackNumber = trackNumber;
        return true;
    }

    /**
     * Loads and returns the currently selected audio track.
     */
    public AudioTrack loadCurrentTrack()
            throws IOException, UnsupportedAudioFileException {

        File[] files = getTracks();

        return new AudioTrack(
                files[currentTrackNumber - 1],
                AudioSystem.getAudioInputStream(files[currentTrackNumber - 1]),
                currentTrackNumber);
    }




}
