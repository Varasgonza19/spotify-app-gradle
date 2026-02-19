package edu.iesam.features.songs.presentation;

import edu.iesam.features.songs.domain.GetSongsUserCase;
import edu.iesam.features.songs.domain.Song;

import java.util.ArrayList;

public class SongView {
    public static void printSong(){

        GetSongsUserCase getSongsUserCase = new GetSongsUserCase();

        ArrayList<Song> songsList = getSongsUserCase.execute();


        System.out.println(songsList);





    }


}
