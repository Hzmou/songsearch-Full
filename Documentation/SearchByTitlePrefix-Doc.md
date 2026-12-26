

# Search by Title Prefix

`SearchByTitlePrefix` builds a title-sorted `RaggedArrayList` from the songs already loaded by `SongCollection`, then searches that list for titles beginning with a prefix.

## What was added

- A `RaggedArrayList<Song>` to store the songs, ordered by title.
- A `Song.CmpTitle` comparator to order and compare songs by title.
- A constructor that loads songs from a `SongCollection`, prints the comparison count for building the list, resets the counter, and prints list statistics.
- A `search(String titlePrefix)` method that creates a title range for the prefix, gets matching songs with `RaggedArrayList.subList`, prints statistics for the results, and returns them in a `Song[]`.
- A `main` method to run a search from the command line. It prints the total number of matches and up to the first 10 results.

The prefix search uses an exclusive upper bound made by incrementing the prefix's last character. For example, the prefix `love` uses `lovf` as its upper bound.

## Compile

Run these commands from the repository root. The project requires Java 25.

```bash
mvn compile
```

## Run the class

Pass the song data file and a non-empty title prefix:

```bash
java -cp target/classes student.SearchByTitlePrefix allSongs.txt love
```

Replace `love` with the prefix you want to search for. The program prints search/list statistics and up to 10 matching songs. The current implementation does not support an empty prefix.

## Run the GUI

Launch the supplied GUI with the song data file:

```bash
java -cp "target/classes:SongSearch.jar" songSearch.SongSearchGUI allSongs.txt
```

The GUI is separate from `SearchByTitlePrefix`. It will use this title-prefix class only if the GUI is configured to call it; adding the class alone does not connect it to the GUI. The existing project documentation describes the GUI for artist-prefix searching.