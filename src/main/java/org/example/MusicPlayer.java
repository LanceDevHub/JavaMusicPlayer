package org.example;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


/**
 * Controls music playback and user interaction.
 * Uses a TrackManager to select and load audio tracks.
 */
public class MusicPlayer {

    private boolean selectTrackManually = true;

    private boolean trackChanged = false;

    // Currently loaded track.
    private AudioTrack currentAudioTrack;

    // Responsible for selecting and loading tracks.
    private final TrackManager trackManager = new TrackManager();


    /**
     * Loads the selected track from the TrackManager and creates
     * a Clip that can be used for playback.
     *
     * @param scanner used when the user needs to select a track
     * @return an initialized Clip, or {@code null} if loading failed
     */
    private Clip createClipForCurrentTrack(Scanner scanner) {
        try {
            if (selectTrackManually) {
                if (!trackManager.selectTrack(scanner)) {
                    return null;
                }
            } else {
                trackManager.advanceToNextTrack();
            }

            currentAudioTrack = trackManager.loadCurrentTrack();

            if (currentAudioTrack == null) {
                return null;
            }

            Clip clip = AudioSystem.getClip();
            clip.open(currentAudioTrack.getStream());

            return clip;

        } catch (FileNotFoundException e) {
            System.out.println("The selected audio file could not be found.");
        }
        catch (UnsupportedAudioFileException e) {
            System.out.println("The selected file uses an unsupported audio format.");
        }
        catch (LineUnavailableException e) {
            System.out.println("The audio device is currently unavailable.");
        }
        catch (IOException e) {
            System.out.println("An error occurred while reading the audio file.");
        }
        return null;
    }

    /**
     * Displays the available playback commands.
     */
    private void printMenu() {
        System.out.println("Current track playing: " + currentAudioTrack.getFileNameShort());
        System.out.println("P = Play");
        System.out.println("S = Stop");
        System.out.println("R = Reset");
        System.out.println("Q = Quit");
        System.out.println("N = Next");
        System.out.println("Select = Select new Track");
        System.out.print("Enter your choice: ");
    }

    /**
     * Reads a command from the user and executes the
     * corresponding playback action.
     *
     * @return the entered command
     */
    private String handlePlayerInput(Scanner scanner, Clip clip) {

        trackChanged = false;
        String response;

        printMenu();
        response = scanner.next().toUpperCase();

        switch (response) {
            case "P" -> clip.start();
            case "S" -> clip.stop();
            case "R" -> clip.setMicrosecondPosition(0);
            case "Q" -> clip.close();
            case "N" -> {
                clip.close();
                selectTrackManually = false;
                trackChanged = true;
            }

            case "SELECT" -> {
                clip.close();
                selectTrackManually = true;
                trackChanged = true;
            }
            default -> System.out.println("Invalid choice!");
        }

        return response;
    }

    /**
     * Starts the music player and processes user input
     * until the application is terminated.
     */
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {

            String response = "";

            while (!response.equals("Q")) {

                Clip clip = createClipForCurrentTrack(scanner);

                if (clip == null) {
                    continue;
                }

                while (!response.equals("Q")) {
                    response = handlePlayerInput(scanner, clip);

                    if (trackChanged) {
                        break;
                    }
                }
            }
        }
    }


}
