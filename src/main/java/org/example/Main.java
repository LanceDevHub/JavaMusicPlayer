package org.example;

import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


public class Main {
    static final String FILEFOLDER = "src/demoTracks";
    static int currentTrack;
    static boolean selectByInput = true;
    static boolean changeTrack = false;
    static String trackName;

    static int getIntInput(Scanner scanner) {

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


    // get track by user-input
    static AudioTrack getAudioTrack(Scanner scanner) {
        int choice;
        AudioTrack audioTrack;

        try {
            File folder = new File(FILEFOLDER);
            File[] files = folder.listFiles();

            if (files == null || files.length == 0) {
                System.out.println("No audio files found.");
                return null;
            }

            System.out.println("=========== AVAILABLE TRACKS ===========");

            for (int i = 0; i < files.length; i++) {
                System.out.println((i + 1) + ") " + files[i].getName());
            }

            System.out.print("Select track [1-" + files.length + "]: ");

            choice = getIntInput(scanner);

            if (choice < 1 || choice > files.length) {
                System.out.println("Invalid selection.");
                return null;
            }

            audioTrack = new AudioTrack(
                    files[choice - 1],
                    AudioSystem.getAudioInputStream(files[choice - 1]),
                    choice);

            return audioTrack;

        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
            return null;
        }
    }

    // get track by id
    static AudioTrack getAudioTrack(int choice) {
        AudioTrack audioTrack;

        try {
            File folder = new File(FILEFOLDER);
            File[] files = folder.listFiles();

            if (files == null || files.length == 0) {
                System.out.println("No audio files found.");
                return null;
            }

            if (choice < 1 || choice > files.length) {
                System.out.println("Invalid selection.");
                return null;
            }

            audioTrack = new AudioTrack(
                    files[choice - 1],
                    AudioSystem.getAudioInputStream(files[choice - 1]),
                    choice);

            return audioTrack;

        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
            return null;
        }
    }

    static void nextTrackID() {
        File folder = new File(FILEFOLDER);
        File[] files = folder.listFiles();

        assert files != null;

        if (currentTrack == files.length) {
            currentTrack = 1;
        } else {
            currentTrack++;
        }
    }

    static Clip openMusicClip(Scanner scanner) {
        AudioTrack audioTrack = null;

        try {
            if (selectByInput) {
                audioTrack = getAudioTrack(scanner);
                assert audioTrack != null;
                currentTrack = audioTrack.getTrackNumber();
            } else {
                nextTrackID();
                audioTrack = getAudioTrack(currentTrack);
            }


            assert audioTrack != null;
            AudioInputStream audioStream = audioTrack.getStream();

            trackName = audioTrack.getFileNameShort();


            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            System.out.println("No problems detected");

            return clip;
        } catch (FileNotFoundException e) {
            System.out.println("Could not locate file: " + e);
        } catch (IOException e) {
            System.out.println("Something went wrong: " + e);
        } catch (LineUnavailableException e) {
            System.out.println("Unable to access audio resource: " + e);
        }
        return null;
    }

    // returns response for loop
    static String musicController(Scanner scanner, Clip clip) {

        changeTrack = false;
        String response;

        System.out.println("Current track playing: " + trackName);
        System.out.println("P = Play");
        System.out.println("S = Stop");
        System.out.println("R = Reset");
        System.out.println("Q = Quit");
        System.out.println("N = Next");
        System.out.println("Select = Select new Track");
        System.out.print("Enter your choice: ");
        response = scanner.next().toUpperCase();

        switch (response) {
            case "P" -> clip.start();
            case "S" -> clip.stop();
            case "R" -> clip.setMicrosecondPosition(0);
            case "Q" -> {
                scanner.close();
                clip.close();
            }
            case "N" -> {
                clip.close();
                selectByInput = false;
            }
            case "SELECT" -> {
                clip.close();
                selectByInput = true;
            }
            default -> System.out.println("Invalid choice!");
        }

        if (response.equals("N") || response.equals("SELECT")) {
            changeTrack = true;
        }

        return response;


    }


    static void main() {

        //  Play audio with Java (.wav, .au, .aiff)

        // AudioInputStream audioStream = null;
        // Search for files
        Scanner scanner = new Scanner(System.in);
        String response = "";
        currentTrack = 1;
        Clip clip;


        // Main loop
        while (!response.equals("Q")) {
            clip = openMusicClip(scanner);
                while (!response.equals("Q")) {
                    response = musicController(scanner, clip);
                    System.out.println(response);
                    if (changeTrack)
                        break;
                }
            }
        }
    }

