package edu.iesam.features.albums.data;

import edu.iesam.features.albums.domain.Album;

import java.util.ArrayList;

public class AlbumMemLocalSource {
    private static AlbumMemLocalSource instance = null;

    private ArrayList<Album> albumsMemStorage = new ArrayList<>();

    private AlbumMemLocalSource() {initData();}


    private void initData(){
        Album album1 = new Album("2026","Vamonos 2.0","001");
        albumsMemStorage.add(album1);

        Album album2 = new Album("2020","Colores","002");
        albumsMemStorage.add(album2);
    }


    public ArrayList<Album> findAll(){
        return albumsMemStorage;
    }

    public void save(Album album){
        albumsMemStorage.add(album);
    }

    public static AlbumMemLocalSource newInstance(){
        if (instance == null) {
            instance = new AlbumMemLocalSource();
        }
        return instance;
    }
}
