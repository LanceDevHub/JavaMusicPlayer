package org.example;

import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


public class Main {
    static final String FILEFOLDER = "src/demoTracks";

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


    static void main() {

        //  Play audio with Java (.wav, .au, .aiff)

        // AudioInputStream audioStream = null;
        // Search for files



        try (Scanner scanner = new Scanner(System.in);
             AudioTrack audioTrack = getAudioTrack(scanner)
        )
        {
            if (audioTrack == null) {
                System.out.println("No track selected.");
                return;
            }
            AudioInputStream audioStream = audioTrack.getStream();
            String trackName = audioTrack.getFileName().substring(0, audioTrack.getFileName().length() - 4);
            int currentTrack = audioTrack.getTrackNumber();

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            System.out.println("No problems detected");

            String response = "";

            while (!response.equals("Q")) {
                System.out.println("Current track playing: " + trackName);
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter your choice: ");
                response = scanner.next().toUpperCase();

                switch (response) {
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid choice!");
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Could not locate file: " + e);
        } catch (IOException e) {
            System.out.println("Something went wrong: " + e);
        } catch (LineUnavailableException e) {
            System.out.println("Unable to access audio resource: " + e);
        } finally {
            System.out.println("Bye!");
        }


    }
}
