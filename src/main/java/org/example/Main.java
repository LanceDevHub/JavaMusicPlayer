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

    static File[] getTracks() {
        File folder = new File(FILEFOLDER);
        File[] files = folder.listFiles();

        if (files == null) {
            return new File[0];
        }

        return files;
    }


    // get track by user-input
    static int askTrackNumber(Scanner scanner) {
        int choice;

        File[] files = getTracks();

        if (files.length == 0) {
            System.out.println("No audio files found.");
            return -1;
        }

        System.out.println("=========== AVAILABLE TRACKS ===========");
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ") " + files[i].getName());
        }

        System.out.print("Select track [1-" + files.length + "]: ");

        choice = getIntInput(scanner);

        if (choice < 1 || choice > files.length) {
            System.out.println("Invalid selection.");
            return -1;

        }
        return choice;

    }

    // get track by id
    static AudioTrack loadTrack(int trackNumber) throws IOException, UnsupportedAudioFileException{
        AudioTrack audioTrack;
        File[] files = getTracks();

        if (files.length == 0) {
            System.out.println("No audio files found.");
            return null;
        }

        if (trackNumber < 1 || trackNumber > files.length) {
            System.out.println("Invalid selection.");
            return null;
        }

        audioTrack = new AudioTrack(
                files[trackNumber - 1],
                AudioSystem.getAudioInputStream(files[trackNumber - 1]),
                trackNumber);

        return audioTrack;


    }

    static void advanceToNextTrack() {
        File[] files = getTracks();

        if (currentTrack == files.length) {
            currentTrack = 1;
        } else {
            currentTrack++;
        }
    }

    static Clip openMusicClip(Scanner scanner) {


        try {
            if (selectByInput) {
                currentTrack = askTrackNumber(scanner);
            } else {
                advanceToNextTrack();
            }

            if (currentTrack == -1) {
                return null;
            }

            AudioTrack audioTrack = loadTrack(currentTrack);

            if (audioTrack == null) {
                return null;
            }
            AudioInputStream audioStream = audioTrack.getStream();

            trackName = audioTrack.getFileNameShort();


            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            System.out.println("No problems detected");

            return clip;
        } catch (FileNotFoundException e) {
            System.out.println("The selected audio file could not be found.");
        }
        catch (UnsupportedAudioFileException e) {
            System.out.println("The selected file is not a supported audio format.");
        }
        catch (LineUnavailableException e) {
            System.out.println("The audio device is currently unavailable.");
        }
        catch (IOException e) {
            System.out.println("An error occurred while reading the audio file.");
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
            if (clip == null) {
                continue;
            }
                while (!response.equals("Q")) {
                    response = musicController(scanner, clip);
                    System.out.println(response);
                    if (changeTrack)
                        break;
                }
            }
        }
    }

