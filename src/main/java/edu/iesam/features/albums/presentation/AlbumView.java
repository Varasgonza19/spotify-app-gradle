package edu.iesam.features.albums.presentation;


import edu.iesam.features.albums.data.AlbumDataRepository;
import edu.iesam.features.albums.data.AlbumMemLocalSource;
import edu.iesam.features.albums.domain.Album;
import edu.iesam.features.albums.domain.GetAlbumUseCase;

import java.util.ArrayList;

public class AlbumView {
    public static void printAlbums(){

        /*GetAlbumUseCase getAlbumUseCase = new GetAlbumUseCase(new AlbumDataRepository(new AlbumMemLocalSource.newInstance()));
        ArrayList<Album> albumsList = getAlbumUseCase.execute();
        System.out.println(albumsList);*/

    }

    public void saveAlbum(){
        printAlbums();
    }
}
