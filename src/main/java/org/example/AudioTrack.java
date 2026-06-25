package org.example;

import javax.sound.sampled.AudioInputStream;
import java.io.File;
import java.io.IOException;

public class AudioTrack implements AutoCloseable {

    private final File file;
    private final AudioInputStream stream;
    private final int trackNumber;

    AudioTrack(File file, AudioInputStream stream, int trackNumber) {
        this.file = file;
        this.stream = stream;
        this.trackNumber = trackNumber;
    }

    public File getFile() {
        return this.file;
    }

    public AudioInputStream getStream() {
        return this.stream;
    }

    public String getFileName() {
        return this.file.getName();
    }

    // getting track name without .wav
    public String getFileNameShort() {
        return this.file.getName().substring(0, this.file.getName().length() - 4);
    }

    public int getTrackNumber() {return this.trackNumber; }

    @Override
    public void close() throws IOException {
        stream.close();
    }

}
