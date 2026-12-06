# SongSearch: implementation and testing

## Implemented

- `Song` provides getters, formats itself as `artist, "title"`, and compares songs by artist, then title.
- `Song` has a `main` method with console checks for its methods.
- `SongCollection` reads songs from a file, stores them in a `Song[]`, sorts the array, and provides it through `getAllSongs()`.
- `SongCollection` has a `main` method that reports the song count and prints up to 10 songs.

## Compile

Run from the repository root:

```bash
mkdir -p out
javac -cp SongSearch.jar -d out src/student/Song.java src/student/SongCollection.java
```

## Run the console checks

Run `Song`'s manual checks:

```bash
java -cp out student.Song
```

Run `SongCollection` with the song data file:

```bash
java -cp out student.SongCollection allSongs.txt
```

These are main-method smoke checks, not JUnit tests.

## Launch the GUI

Run the GUI with the compiled project classes before the GUI JAR on the classpath, so it can load the project’s `SongCollection`:

```bash
java -cp "out:SongSearch.jar" songSearch.SongSearchGUI allSongs.txt
```

In the GUI, use **Browse** and try searching for a song known to be in `allSongs.txt`.

## Validation note

A successful launch confirms the GUI starts, but not that every song parsed correctly. Check the console results and GUI search results against known entries in the data file.