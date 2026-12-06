/**
 * File: SongCollection.java
 ************************************************************************
 *                     Revision History (newest first)
 ************************************************************************
 *
 * 8.2016 - Anne Applin - formatting and JavaDoc skeletons added
 * 2015 -   Prof. Bob Boothe - Starting code and main for testing
 ************************************************************************
 */
package student;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Stream;

/**
 * SongCollection.java Reads the specified data file and build an array of
 * songs.
 *
 * @author boothe
 */
public class SongCollection {

    private Song[] songs;

    /**
     * Note: in any other language, reading input inside a class is simply not
     * done!! No I/O inside classes because you would normally provide
     * precompiled classes and I/O is OS and Machine dependent and therefore not
     * portable. Java runs on a virtual machine that IS portable. So this is
     * permissable because we are programming in Java and Java runs on a virtual
     * machine not directly on the hardware.
     *
     * @param filename The path and filename to the datafile that we are using
     * must be set in the Project Properties as an argument.
     */
    public SongCollection(String filename) {

        ArrayList<Song> songList = new ArrayList<>();
        Scanner Scanner = null;
        String line = null;
        File file = new File(filename);
        String artistToken = "";
        String titleToken = "";
        StringBuilder lyricsToken = new StringBuilder();

        try {
            Scanner = new Scanner(file);
        } catch (FileNotFoundException err) {
            System.out.println("File not Found.");
            System.exit(1);

        }

        while (Scanner.hasNext()) {

            line = Scanner.nextLine();
            if (line.startsWith("ARTIST=")) {
                artistToken = line.substring(8, line.length() - 1);
            }
            if (line.startsWith("TITLE=")) {
                titleToken = line.substring(7, line.length() - 1);
            } else {

                if (line.startsWith("LYRICS=")) {
                    line = line.substring(8, line.length() - 1);
                    lyricsToken.append(line).append("\n");

                }
                while (line.indexOf('"') == -1) {

                    line = Scanner.nextLine();
                    lyricsToken.append(line).append("\n");

                }

                if (line.startsWith("\"")) {

                    songList.add(new Song(artistToken, titleToken,
                            lyricsToken.toString()));
                    lyricsToken.setLength(0);
                }

            }

        }

        Scanner.close();

        songs = new Song[songList.size()];
        songList.toArray(songs);
        Arrays.sort(songs);

    }

    /**
     * this is used as the data source for building other data structures
     *
     * @return the songs array
     */
    public Song[] getAllSongs() {
        return songs;
    }

    /**
     * unit testing method
     *
     * @param args
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("usage: prog songfile");
            return;
        }

        SongCollection sc = new SongCollection(args[0]);
        Song[] list = sc.getAllSongs();

        System.out.printf("Total songs =  %d, first 10 songs: \n", list.length);
        Stream.of(list).limit(10).forEach(System.out::println);
   
    }

}
