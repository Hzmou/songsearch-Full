# Song Search

A Java-based application for searching and ranking songs by artist, title, or lyrics. The project uses custom data structures and Java collection classes to organize songs and efficiently process search queries.

## Features

- Search for songs by artist name prefix
- Search for songs by title prefix
- Search for songs by individual lyric words
- Search for ordered lyric phrases
- Rank lyric phrase matches based on the distance between matched words
- Sort songs using Java's natural ordering and custom comparators
- Run searches through a graphical user interface or command line

## Project Structure

- `Song.java` represents a song and stores its artist, title, and lyrics.
- `SongCollection.java` loads songs from a data file.
- `SearchByArtistPrefix.java` searches for artist name prefixes.
- `SearchByTitlePrefix.java` searches for title prefixes.
- `SearchByLyricsWords.java` searches for songs containing specified lyric words.
- `SearchByLyricsPhrase.java` searches for ordered phrases in song lyrics.
- `PhraseRanking.java` calculates the rank of a lyrics phrase match.
- `RaggedArrayList.java` provides the project's ragged-array data structure.
- `SongSearch.jar` contains the graphical user interface.

## Requirements

- Java 25 or a compatible JDK
- Apache Maven
- The song data file, such as `allSongs.txt`

## Compile the Project

Run the following command from the project root:

```bash
mvn compile
java -cp "target/classes:SongSearch.jar" songSearch.SongSearchGUI allSongs.txt
```
