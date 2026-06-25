package org.example;

import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


public class Main {
    static final String FILE_FOLDER = "src/demoTracks";
    static int currentTrackNumber;
    static boolean selectTrackManually = true;
    static boolean trackChanged = false;
    static AudioTrack currentAudioTrack;
    private static final int INVALID_TRACK_NUMBER = -1;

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
        File[] files = new File(FILE_FOLDER).listFiles();
        return files == null ? new File[0] : files;
    }


    // get track by user-input
    static int askTrackNumber(Scanner scanner) {
        File[] files = getTracks();

        if (files.length == 0) {
            System.out.println("No audio files found.");
            return INVALID_TRACK_NUMBER;
        }

        System.out.println("=========== AVAILABLE TRACKS ===========");
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ") " + files[i].getName());
        }

        System.out.print("Select track [1-" + files.length + "]: ");

        int trackNumber = getIntInput(scanner);

        if (trackNumber < 1 || trackNumber > files.length) {
            System.out.println("Invalid selection.");
            return INVALID_TRACK_NUMBER;

        }
        return trackNumber;

    }

    // get track by id
    static AudioTrack loadTrack(int trackNumber) throws IOException, UnsupportedAudioFileException{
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

    static void advanceToNextTrack() {
        File[] files = getTracks();

        if (currentTrackNumber == files.length) {
            currentTrackNumber = 1;
        } else {
            currentTrackNumber++;
        }
    }

    static Clip createClipForCurrentTrack(Scanner scanner) {
        try {
            if (selectTrackManually) {
                currentTrackNumber = askTrackNumber(scanner);
            } else {
                advanceToNextTrack();
            }

            if (currentTrackNumber == INVALID_TRACK_NUMBER) {
                return null;
            }

            currentAudioTrack = loadTrack(currentTrackNumber);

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
            currentTrackNumber = 1;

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

