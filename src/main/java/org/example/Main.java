package org.example;

import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


public class Main {
    static void main() {

        //  Play audio with Java (.wav, .au, .aiff)

        String filePath = "src/demoTracks/DemoArtist - Demo 1.wav";
        File file = new File(filePath);




        try (Scanner scanner = new Scanner(System.in);
             AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)
        ){
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            System.out.println("No problems detected");

            String response = "";

            while (!response.equals("Q")) {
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
        } catch (UnsupportedAudioFileException e) {
            System.out.println("Audio file is not supported: " + e);
        } catch (LineUnavailableException e) {
            System.out.println("Unable to access audio resource: " + e);
        } finally {
            System.out.println("Bye!");
        }


    }
}
