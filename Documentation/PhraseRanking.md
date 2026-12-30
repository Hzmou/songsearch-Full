# PhraseRanking — Part 9

## Purpose

`PhraseRanking` finds songs whose lyrics contain the words of a search phrase in order, then ranks each matching song by how closely those words occur together.

## How Ranking Works

The search is case-insensitive and matches whole words. Punctuation and whitespace between phrase words are allowed, and common words must still match. A match’s rank is the character length from the start of its first word through the end of its last word. If a song contains multiple matches, its best (shortest) rank is used.

The program reads a song file and search phrase from the command line, then prints each song with a valid match and its rank, artist, and title.


# PhraseRanking Design

## Approach

`PhraseRanking` ranks a song by finding the shortest lyric span that contains every word in the search phrase in the required order. The lyrics and search phrase are converted to lowercase, while punctuation, line breaks, and repeated whitespace are normalized to make phrase matching consistent across the full song text.

The class uses `findExactMatch` to locate individual words and `rankPhrase` to search for all possible occurrences of the complete phrase. The rank is the number of characters from the beginning of the first matched word to the end of the last matched word. A song with a shorter rank is a better match.

## `findExactMatch`

`findExactMatch(String word, int position, String lyrics)` searches for a word without allowing partial matches. It begins searching at `position` using `String.indexOf()` and checks the characters before and after the candidate.

A match is accepted only when the candidate is separated from neighboring letters. This prevents a search for `love` from matching inside words such as `glove` or `lovelorn`.

If the candidate is only part of a longer word, the method continues searching after that candidate until it finds an exact match or reaches the end of the lyrics. If no exact match exists, it returns `-1`.

## `rankPhrase`

`rankPhrase(String lyrics, String lyricsPhrase)` returns the best rank found in a song.

The method:

1. Converts both strings to lowercase.
2. Normalizes line breaks and whitespace in the lyrics.
3. Removes punctuation from the lyrics.
4. Splits the phrase into individual words.
5. Searches for the first word of the phrase.
6. Searches for each remaining word in order, starting after the previously found word.
7. Calculates the character span from the first word through the last word.
8. Keeps the smallest span found because it represents the best match in the song.

If no complete ordered match is found, the method returns `-1`. Songs with valid ranks can then be printed from lowest rank to highest rank.

## Current Implementation Note

The current [`PhraseRanking.java`](src/student/PhraseRanking.java) implementation also needs final verification of two areas:

- `findExactMatch` should safely handle the case where `indexOf` returns `-1`.
- `rankPhrase` must return `rank` after a valid phrase is found, rather than always reaching the current `return -1`.

## Compile and Run `PhraseRanking`

The project should be compiled first from the project root:

```bash
mvn compile
java -cp target/classes student.PhraseRanking allSongs.txt "[The phrase you are looking for]"