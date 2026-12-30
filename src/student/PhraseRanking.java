package student;

public class PhraseRanking {

    /*
      * Helper method that finds the exact match of a phrase so we do not get approximations of the word.

     */
    public static int findExactMatch(String word, int position, String lyrics) {

        int startOfWord;
        startOfWord = lyrics.indexOf(word, position);

        if (startOfWord == -1) {
            return -1;
        }

        boolean backspace = false;
        boolean frontspace = false;
        int wordEnds = startOfWord + word.length();
        boolean spaceFound = frontspace && backspace;

        while (startOfWord > 0 && wordEnds < lyrics.length() && !spaceFound) {

            if (Character.isLetter(lyrics.charAt(startOfWord - 1))) {
                position = startOfWord + 1;
                frontspace = true;
            } else {
                frontspace = true;
            }
            if (Character.isLetter(lyrics.charAt(wordEnds))) {
                position = wordEnds;
                backspace = true;

            } else {
                backspace = true;
            }
            spaceFound = frontspace && backspace;

            if (!spaceFound) {

                startOfWord = lyrics.indexOf(word, position);
                wordEnds = startOfWord + word.length();
            }

        }

        return startOfWord;

    }

    static int rankPhrase(String lyrics, String lyricsPhrase) {

        int startPos = 0;
        int endPos;

        lyrics = lyrics.toLowerCase();
        lyricsPhrase = lyricsPhrase.toLowerCase();
        // remove all extras from the lyrics and the phrase: white space, newlines, single letters.
        String editedLyrics = lyrics.replace("\n", " ").replace("\r", " ")
                .replaceAll("[^a-zA-Z ]", " ")
                .trim().replaceAll("\\s+", " ");

        String editedPhrase = lyricsPhrase.replace("\n", " ")
                .replace("\n", "").trim().replaceAll("\\s+", " ");

        int lyricsLen = editedLyrics.length();
        int rank = lyricsLen;
        int currentRank = lyricsLen;

        if (editedLyrics.contains(editedPhrase)) {

            return editedPhrase.length();

        }
        // if the phrase is not found, we need to check each word in the phrase
        String[] words = editedPhrase.split(" ");

        if (startPos == -1) {

            return -1;

        }

        boolean foundPhrase = false;

        while (startPos != -1) {

            endPos = startPos + words[0].length();

            for (int i = 1; i < words.length && endPos > 0; ++i) {
                endPos = findExactMatch(words[i], endPos, editedLyrics);

                if (endPos >= 0) {
                    endPos += words[i].length();

                }
            }

            // update the current rank now.
            currentRank = endPos - startPos;

            // update the rank if the current rank is greater than zero
            // or greater than the rank we have so far.
            if (currentRank > 0 && currentRank < rank) {

                rank = currentRank;
                foundPhrase = true;

            }

            // update the start position
            startPos = findExactMatch(words[0], startPos + 1, editedLyrics);

        }
        if (foundPhrase) {
            return rank;
        } else {
            return -1;
        }

    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.err.println("usage: prog songfile [search string]");
            return;
        }

        SongCollection sc = new SongCollection(args[0]);

        Song[] songs = sc.getAllSongs();

        String lyrics;
        int rankCount = 0;
        String lyricsPhrase = args[1];

        System.out.println("Searching for:" + lyricsPhrase);

        for (Song song : songs) {

            lyrics = song.getLyrics();

            int rank = rankPhrase(lyrics, lyricsPhrase);

            if (rank > 0) {

                System.out.println(rank + " " + song.getArtist() + "\"" + song.getTitle() + "\"");
                rankCount++;
            }

        }

        System.out.println("Total songs found " + rankCount);

    }


}
