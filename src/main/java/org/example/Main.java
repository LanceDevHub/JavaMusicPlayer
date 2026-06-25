package org.example;

import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


public class Main {

    static boolean selectTrackManually = true;
    static boolean trackChanged = false;
    static AudioTrack currentAudioTrack;

    static Clip createClipForCurrentTrack(Scanner scanner) {
        try {
            if (selectTrackManually) {
                TrackManager.currentTrackNumber = TrackManager.askTrackNumber(scanner);
            } else {
                TrackManager.advanceToNextTrack();
            }

            if (TrackManager.currentTrackNumber == TrackManager.INVALID_TRACK_NUMBER) {
                return null;
            }

            currentAudioTrack = TrackManager.loadTrack(TrackManager.currentTrackNumber);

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

    static void printMenu(String trackName) {
        System.out.println("Current track playing: " + trackName);
        System.out.println("P = Play");
        System.out.println("S = Stop");
        System.out.println("R = Reset");
        System.out.println("Q = Quit");
        System.out.println("N = Next");
        System.out.println("Select = Select new Track");
        System.out.print("Enter your choice: ");
    }

    // returns response for loop
    static String musicController(Scanner scanner, Clip clip) {

        trackChanged = false;
        String response;

        printMenu(currentAudioTrack.getFileNameShort());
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


    static void main() {

        //  Play audio with Java (.wav, .au, .aiff)
        try (Scanner scanner = new Scanner(System.in);){
            String response = "";
            TrackManager.currentTrackNumber = 1;

            // Main loop

            // Select and load a track
            while (!response.equals("Q")) {
                Clip clip = createClipForCurrentTrack(scanner);
                if (clip == null) {
                    continue;
                }

                // Control the currently loaded track
                while (!response.equals("Q")) {
                    response = musicController(scanner, clip);
                    if (trackChanged)
                        break;
                }
            }

        }



        }
    }

