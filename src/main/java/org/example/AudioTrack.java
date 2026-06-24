package org.example;

import javax.sound.sampled.AudioInputStream;
import java.io.File;

public class AudioTrack {

    private final File file;
    private final AudioInputStream stream;

    AudioTrack(File file, AudioInputStream stream) {
        this.file = file;
        this.stream = stream;
    }

    public File getFile() {
        return file;
    }

    public AudioInputStream getStream() {
        return stream;
    }

    public String getFileName() {
        return file.getName();
    }
}
