package student;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SearchByLyricsWordsTest {

    @TempDir
    Path tempDir;

    private SearchByLyricsWords search;

    @BeforeEach
    void setUp() throws IOException {
        Path songsFile = tempDir.resolve("songs.txt");
        Files.writeString(songsFile, """
                ARTIST="Artist A"
                TITLE="First"
                LYRICS="we need blue sky"
                "
                ARTIST="Artist B"
                TITLE="Second"
                LYRICS="we need blue ocean"
                "
                ARTIST="Artist C"
                TITLE="Third"
                LYRICS="we want green sky"
                "
                """);

        search = new SearchByLyricsWords(new SongCollection(songsFile.toString()));
    }

    @Test
    void searchFindsSongsContainingEverySearchTerm() {
        assertArrayEquals(
                new String[]{"First"},
                titles(search.search("blue sky")));

        assertArrayEquals(
                new String[]{"First", "Second"},
                titles(search.search("blue need")));
    }

    @Test
    void searchIgnoresCasePunctuationCommonWordsAndSingleLetters() {
        assertArrayEquals(
                new String[]{"First", "Second"},
                titles(search.search("WE, need no x!")));
    }

    @Test
    void searchReturnsEmptyForUnknownOrOnlyIgnoredTerms() {
        assertArrayEquals(new String[0], titles(search.search("missingword")));
        assertArrayEquals(new String[0], titles(search.search("we no x")));
    }

    @Test
    void searchRejectsNullQuery() {
        assertThrows(IllegalArgumentException.class, () -> search.search(null));
    }

    private static String[] titles(Song[] songs) {
        return Arrays.stream(songs)
                .map(Song::getTitle)
                .toArray(String[]::new);
    }
}