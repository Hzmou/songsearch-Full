/**
 * File: SearchByArtistPrefix.java
 *****************************************************************************
 *                       Revision History
 *****************************************************************************
 *
 * 8/2015 Anne Applin - Added formatting and JavaDoc
 * 2015 - Bob Boothe - starting code
 *****************************************************************************
 *
 */
package student;

import java.util.*;
import java.util.stream.Stream;

/**
 * Search by Artist Prefix searches the artists in the song database for artists
 * that begin with the input String
 *
 * @author Bob Booth
 */

public class SearchByArtistPrefix {

    // keep a local direct reference to the song array
    private Song[] songs;

    /**
     * constructor initializes the property. [Done]
     *
     * @param sc a SongCollection object
     */
    public SearchByArtistPrefix(SongCollection sc) {
        songs = sc.getAllSongs();
    }

    /**
     * find all songs matching artist prefix uses binary search should operate
     * in time log n + k (# matches) converts artistPrefix to lowercase and
     * creates a Song object with artist prefix as the artist in order to have a
     * Song to compare. walks back to find the first "beginsWith" match, then
     * walks forward adding to the arrayList until it finds the last match.
     *
     * @param artistPrefix all or part of the artist's name
     * @return an array of songs by artists with substrings that match the
     * prefix
     */
    public Song[] search(String artistPrefix) {

        // count each comparison made by the binary search
        Comparator<Song> artistComparator = new Song.CmpArtist();

        // create a song that has the artist pref as artist. 
        Song searchSong = new Song(artistPrefix, "", "");

        // use binary search to find a match
        int binarySearchIndex = Arrays.binarySearch(songs, searchSong, artistComparator);

        // binary search comparison count
        int binarySearchCount = ((CmpCnt) artistComparator).getCmpCnt();

        int frontComparisons = 0;
        int listComparisons = 0;
        int firstMatchIndex;

        if (binarySearchIndex < 0) {

            firstMatchIndex = -binarySearchIndex - 1;

        } else {

            // binary search found a match , now walk back to find the first match
            firstMatchIndex = binarySearchIndex;
            boolean foundFirstMatch = true;

            while (foundFirstMatch) {

                if (firstMatchIndex > 0) {

                    int previousIndex = firstMatchIndex - 1;
                    String previousArtist = songs[previousIndex].getArtist();

                    frontComparisons++;
                    foundFirstMatch = previousArtist.regionMatches(
                            true, 0, artistPrefix, 0, artistPrefix.length());

                    if (foundFirstMatch) {
                        firstMatchIndex = previousIndex;
                    } else {
                        foundFirstMatch = false;
                    }

                }

            }

        }

        // starting at the first possible match, collect all consecutive matches. 
        ArrayList<Song> matches = new ArrayList<>();
        int currentIndex = firstMatchIndex;
        boolean currentSongMatches = true;

        while (currentSongMatches) {

            if (currentIndex < songs.length) {

                String currentArtist = songs[currentIndex].getArtist();

                listComparisons++;
                currentSongMatches = currentArtist.regionMatches(
                        true, 0, artistPrefix, 0, artistPrefix.length());

                if (currentSongMatches) {
                    matches.add(songs[currentIndex]);
                    currentIndex++;
                }

            } else {

                currentSongMatches = false;

            }

        }



    // now print the comparison counts for the binary search, 
    // walking back to find the first match and walking forward to find all matches.
    
    int totalComparisons = binarySearchCount + frontComparisons + listComparisons;
    int log2N = 0;

    if (songs.length > 1) {
        log2N = (int) (Math.log(songs.length) / Math.log(2));
    }

    System.out.println("Searching for " + artistPrefix);
    System.out.println("Index from binary search is: " + binarySearchIndex);
    System.out.println("Binary search comparisons: " + binarySearchCount);
    System.out.println("First match is at: " + firstMatchIndex);
    System.out.println("Comparisons to find first match: " + frontComparisons);
    System.out.println("Comparisons to build the list: " + listComparisons);
    System.out.println("Actual comparisons: " + totalComparisons);
    System.out.println("k is " + matches.size());
    System.out.println("log_2(n) is " + log2N);
    System.out.println("Theoretical k + log_2(n) is "
            + (matches.size() + log2N));






        return matches.toArray(new Song[matches.size()]);

    }

    /**
     * testing method for this unit
     *
     * @param args command line arguments set in Project Properties - the first
     * argument is the data file name and the second is the partial artist name,
     * e.g. be which should return beatles, beach boys, bee gees, etc.
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("usage: prog songfile [search string]");
            return;
        }

        SongCollection sc = new SongCollection(args[0]);
        SearchByArtistPrefix sbap = new SearchByArtistPrefix(sc);

        if (args.length > 1) {
            System.out.println("searching for: " + args[1]);
            Song[] byArtistResult = sbap.search(args[1]);

            Stream.of(byArtistResult).forEach(System.out::println);
            System.out.println("Total matches: " + byArtistResult.length);
            Stream.of(sc).limit(10).forEach(System.out::println);
        }
    }
}
