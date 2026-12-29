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

        int startPos;
        int endPos;


        lyrics = lyrics.toLowerCase();
        lyricsPhrase = lyricsPhrase.toLowerCase();


        return -1;
    }




    public static void main(String[] args) {

    }
}
