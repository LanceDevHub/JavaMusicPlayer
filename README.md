# Java Console Music Player

A simple console-based music player written in Java using the Java Sound API. The project demonstrates object-oriented design, class separation, and basic audio playback of `.wav` files.

## Features

* Play, stop, and reset audio playback
* Select a track manually
* Skip to the next track
* Automatically loads audio files from the `src/demoTracks` folder
* Basic error handling for missing or unsupported audio files

## Project Structure

| Class          | Responsibility                                       |
| -------------- | ---------------------------------------------------- |
| `Main`         | Application entry point                              |
| `MusicPlayer`  | Handles user interaction and playback control        |
| `TrackManager` | Manages track selection and loading                  |
| `AudioTrack`   | Represents a single audio track and its audio stream |

## Controls

| Command  | Action               |
| -------- | -------------------- |
| `P`      | Play                 |
| `S`      | Stop                 |
| `R`      | Reset                |
| `N`      | Next track           |
| `SELECT` | Select another track |
| `Q`      | Quit                 |

## Requirements

* Java 17+ (or any version supporting the Java Sound API)
* Audio files in `.wav` format
* Audio files placed inside:

```text
src/demoTracks
```

## Purpose

This project was created to practice:

* Object-oriented programming
* Class design and encapsulation
* Refactoring procedural code into maintainable components
* Working with the Java Sound API
