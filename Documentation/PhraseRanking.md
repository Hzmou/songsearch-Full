# PhraseRanking — Part 9

## Purpose

`PhraseRanking` finds songs whose lyrics contain the words of a search phrase in order, then ranks each matching song by how closely those words occur together.

## How Ranking Works

The search is case-insensitive and matches whole words. Punctuation and whitespace between phrase words are allowed, and common words must still match. A match’s rank is the character length from the start of its first word through the end of its last word. If a song contains multiple matches, its best (shortest) rank is used.

The program reads a song file and search phrase from the command line, then prints each song with a valid match and its rank, artist, and title.


