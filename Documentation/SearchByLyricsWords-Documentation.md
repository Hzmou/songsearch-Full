
# SearchByLyricsWords — Part 7

## Purpose

`SearchByLyricsWords` is intended to find songs by searching words in their lyrics, rather than searching by artist or title.

## Existing project support

- [`Song.java`](../src/student/Song.java) stores each song’s lyrics and provides them through `getLyrics()`.
- [`SongCollection.java`](../src/student/SongCollection.java) loads songs from the data file and provides them through `getAllSongs()`.

## Constructor and Statistics

The `SearchByLyricsWords` constructor receives a `SongCollection` and uses its already-loaded songs to build the data structure used for lyric-word searches. It processes each song’s lyrics according to the word-separation rules in Part 7 and adds the resulting entries in the order required by the comparator. It does not reread the song data file.

After building the structure, the constructor reports:

- **Construction comparisons** — the number of comparator calls made while adding entries, obtained from the comparator’s `CmpCnt`.
- **Data-structure statistics** — call `stats()` on the `RaggedArrayList` to report its total size, level-1 array usage, and minimum, average, and maximum level-2 array usage.

## Compile and Run `SearchByLyricsWords`

Run these commands from the project root. The project requires Java 25.

Compile the project:

```bash
mvn compile
java -cp target/classes student.SearchByLyricsWords allSongs.txt "example Word"

```
to run the GUI:

```bash
mvn compile
java -cp "target/classes:SongSearch.jar" songSearch.SongSearchGUI allSongs.txt
```