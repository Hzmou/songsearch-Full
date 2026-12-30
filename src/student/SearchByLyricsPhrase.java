package student;

import java.util.TreeSet;
import java.util.stream.Stream;

public class SearchByLyricsPhrase {

    public Song[] songs;
    private PhraseRanking phraseRanking;

    public SearchByLyricsPhrase(SongCollection songCollection) {

        songs = songCollection.getAllSongs();

    }

    /* Search for songs containing the given lyrics phrase  using the PhraseRanking to rank matches 
  are returned in descending order of rank. */
    public Song[] search(String lyricsPhrase) {

        TreeSet<Song> foundSongs = new TreeSet<>();

        for (Song song : songs) {

            String lyrics = song.getLyrics();
            int rank = phraseRanking.rankPhrase(lyrics, lyricsPhrase);
            if (rank > 0) {
                foundSongs.add(song);
            }

        }

        return foundSongs.toArray(Song[]::new);

    }

    public void main(String[] args) {

        if (args.length == 0) {

            System.err.println("Usage: java SearchByLyricsPhrase <lyricsPhrase>");
            return;

        }

        SongCollection sc = new SongCollection(args[0]);
        SearchByLyricsPhrase sblp = new SearchByLyricsPhrase(sc);

        if (args.length > 1) {
            System.out.println("searching for: " + args[1]);
            Song[] byPhraseResult = sblp.search(args[1]);

            System.out.println("Total Songs = " + byPhraseResult.length
                    + ", first songs: ");
            Stream.of(byPhraseResult).limit(10).forEach(System.out::println);

        }

    }

}
