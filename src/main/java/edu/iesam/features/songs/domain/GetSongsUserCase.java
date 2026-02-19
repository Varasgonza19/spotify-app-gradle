package edu.iesam.features.songs.domain;

import java.util.ArrayList;

public class GetSongsUserCase {

    public ArrayList<Song> execute(){

        Song song = new Song();
        song.setTitle("Macarena");
        song.setDuration("4:00:00");
        song.setGender("Pop");
        song.setSinger("Los del Río");

        Song song1 = new Song();
        song.setTitle("Te boté");
        song.setDuration("6:00:00");
        song.setGender("Reggaeton");
        song.setSinger("Bad Bunny");


        ArrayList<Song> songs = new ArrayList<>();
        songs.add(song);
        songs.add(song1);

        return songs;

    }


}
