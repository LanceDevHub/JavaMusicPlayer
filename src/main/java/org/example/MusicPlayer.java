package org.example;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class MusicPlayer {
    private boolean selectTrackManually = true;
    private boolean trackChanged = false;
    private AudioTrack currentAudioTrack;
    private final TrackManager trackManager = new TrackManager();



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

    // returns response for loop
    private String musicController(Scanner scanner, Clip clip) {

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

    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {

            String response = "";

            while (!response.equals("Q")) {

                Clip clip = createClipForCurrentTrack(scanner);

                if (clip == null) {
                    continue;
                }

                while (!response.equals("Q")) {
                    response = musicController(scanner, clip);

                    if (trackChanged) {
                        break;
                    }
                }
            }
        }
    }


}
