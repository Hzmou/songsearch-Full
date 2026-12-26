package student;

import java.util.Comparator;
import java.util.stream.Stream;

public class SearchByTitlePrefix {

    private RaggedArrayList<Song> songsByTitle;
    private Comparator<Song> comp;

    public SearchByTitlePrefix(SongCollection songCollection) {

        comp = new Song.CmpTitle();

        songsByTitle = new RaggedArrayList<Song>(comp);

        Song[] collectionSongs = songCollection.getAllSongs();

        for (Song song : collectionSongs) {
            songsByTitle.add(song);
        }

        System.out.println("Number of Comparisons to build the Titles list: "
                + ((CmpCnt) comp).getCmpCnt());

        ((CmpCnt) comp).resetCmpCnt();

        songsByTitle.stats();

    }

    public Song[] search(String titlePrefix) {

        Song firstTitle = new Song("", titlePrefix, "");

        int lastIndex = titlePrefix.length() - 1;

        String nextPrefix = titlePrefix.substring(0, lastIndex)
                + (char) (titlePrefix.charAt(lastIndex) + 1);

        Song endTitle = new Song("", nextPrefix, "");

        RaggedArrayList<Song> result = songsByTitle.subList(firstTitle, endTitle);

        result.stats();

        Song[] results = new Song[result.size()];
        return result.toArray(results);

    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("usage: prog songfile [search string]");
            return;
        }

        SongCollection sc = new SongCollection(args[0]);
        SearchByTitlePrefix snap = new SearchByTitlePrefix(sc);

        if (args.length > 1) {
            System.out.println("searching for: " + args[1]);
            Song[] byTitleResults = snap.search(args[1]);

            System.out.println("Total Songs = " + byTitleResults.length
                    + ", first songs: ");
            Stream.of(byTitleResults).limit(10).forEach(System.out::println);

        }
    }

}
