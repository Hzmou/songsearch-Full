## Part 2: Artist Prefix Search

### Compile

From the repository root, compile the classes:

```bash
mkdir -p out
javac -cp SongSearch.jar -d out \
  src/student/CmpCnt.java \
  src/student/Song.java \
  src/student/SongCollection.java \
  src/student/SearchByArtistPrefix.java
```

### Run the search from the terminal

Pass the song data file and an artist prefix as arguments. For example, to search for artists beginning with “Be”:

```bash
java -cp "out:SongSearch.jar" student.SearchByArtistPrefix allSongs.txt Be
```

The program prints the matching songs and the number of matches. This runs the class’s `main()` method; it is a manual console test, not a JUnit test.

### Run the GUI

Launch the GUI with the same song data file:

```bash
java -cp "out:SongSearch.jar" songSearch.SongSearchGUI allSongs.txt
```

Use **Browse** in the GUI to try an artist-prefix search and inspect the results.

### Notes

- Run these commands from the repository root so the source and data-file paths resolve.
- The classpath puts `out` before `SongSearch.jar`, so the GUI uses the locally compiled project classes.
- Confirm the search results against known artists in `allSongs.txt`. Binary search depends on the songs being sorted with an ordering compatible with the artist comparator.