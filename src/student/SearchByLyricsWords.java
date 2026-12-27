package student;

import java.time.Duration;
import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchByLyricsWords {

    private static Map<String, Set<Song>> lyricToSongMap;
    private static  Set<String> commonWords;

      public SearchByLyricsWords(SongCollection sc) {
        // Pattern finds all words [a-zA-Z] that are longer than 1 character, greedily
        Pattern pattern = Pattern.compile("[a-zA-Z]{2,}+");
        lyricToSongMap = new TreeMap<>();

        Instant start = Instant.now();

        commonWords = new LinkedHashSet<>();
        String common = "the of and a to in is you that it he for was on\n"
                + " are as with his they at be this from I have or\n"
                + " by one had not but what all were when we there\n"
                + " can an your which their if do will each how them\n"
                + " then she many some so these would into has more\n"
                + " her two him see could no make than been its now\n"
                + " my made did get our me too";
        String[] words = common.split("\\s+"); // splits by whitespace
        for (String word : words) {
            commonWords.add(word);
        }
        // iterate through all songs in the SongCollection
        for (Song song : sc.getAllSongs()) {
            // find all values that match the regex
            Matcher matcher = pattern.matcher(song.getLyrics().toLowerCase());

            // iterate through found matches
            while (matcher.find()) {
                // if the match is a common word, exclude it
                if (!commonWords.contains(matcher.group())) {
                    Set<Song> songSet = lyricToSongMap.get(matcher.group());

                    // if the songSet doesn't exist, create it
                    if (songSet == null) {
                        songSet = new TreeSet<>();
                    }

                    // add the song to the set of songs and the word to the map as a key with the set of songs as the value
                    songSet.add(song);
                    lyricToSongMap.put(matcher.group(), songSet);
                }
            }
        }
        Instant end = Instant.now();
        System.out.printf("%19s: %.3fs%n", "Execution Time", Duration.between(start, end).toMillis() / 1000D);
    }

    

    public void statistics() {

        // track the number of keys and reference in the entire lyricsMap.
        long numberOfKeys = lyricToSongMap.size();
        long songReferences = 0;

        // count the number of song references in the lyricsMap.
        for (Set<Song> songs : lyricToSongMap.values()) {

            songReferences += songs.size();

        }

        long mapSpace = 2 * numberOfKeys;
        long setsSpace = songReferences;
        long totalSpace = mapSpace + setsSpace;

        System.out.printf("%19s: %d%n", "Number of Keys", numberOfKeys);
        System.out.printf("%19s: %d%n", "Song References", songReferences);
        System.out.printf("%19s: %d%n", "Map Space", mapSpace);
        System.out.printf("%19s: %d%n", "Sets Space", setsSpace);
        System.out.printf("%19s: %d%n", "Total Space", totalSpace);

    }

   public void top10Words() {
    SortedMap<String, Integer> top10Words = new TreeMap<>();
    Instant start = Instant.now();

    for (Map.Entry<String, Set<Song>> entry : lyricToSongMap.entrySet()) {
        int count = entry.getValue().size();

        if (top10Words.size() < 10) {
            top10Words.put(entry.getKey(), count);
        } else {
            Map.Entry<String, Integer> leastFrequent = top10Words.entrySet()
                    .stream()
                    .min(Map.Entry.comparingByValue())
                    .orElseThrow();

            if (count > leastFrequent.getValue()) {
                top10Words.remove(leastFrequent.getKey());
                top10Words.put(entry.getKey(), count);
            }
        }
    }

    Instant end = Instant.now();
    System.out.printf("%19s: %.3fs%n", "Top 10 Analysis Time",
            Duration.between(start, end).toMillis() / 1000D);

    System.out.println("Top 10 most common words:");
    top10Words.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                    .thenComparing(Map.Entry.comparingByKey()))
            .forEach(entry -> System.out.printf(
                    "%s: %d songs%n",
                    entry.getKey(),
                    entry.getValue()));
}

public void Search(String lyricsWords){


    if(lyricsWords == null){

        throw new IllegalArgumentException("Search string cannot be null");

    }


    Set<String> queryWords = new LinkedHashSet<>();
    // Pattern finds all words [a-zA-Z] that are longer than 1 character, 
    // greedily
    Pattern pattern = Pattern.compile("[a-zA-Z]{2,}+");
    Matcher matcher = pattern.matcher(lyricsWords.toLowerCase());


    


}

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("usage: prog songfile");
            return;
        }

        SongCollection sc = new SongCollection(args[0]);
        SearchByLyricsWords lyricsSearch = new SearchByLyricsWords(sc);
        lyricsSearch.statistics();
        lyricsSearch.top10Words();
    }

}
