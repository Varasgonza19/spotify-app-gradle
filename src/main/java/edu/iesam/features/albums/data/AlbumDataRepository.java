package edu.iesam.features.albums.data;

import edu.iesam.features.albums.domain.Album;
import edu.iesam.features.albums.domain.AlbumRepository;

import java.util.ArrayList;

public class AlbumDataRepository implements AlbumRepository{

        private AlbumDataRepository albumDataRepository;

        public AlbumDataRepository(AlbumMemLocalSource albumMemLocalDataSource) {
        }

        public void setAlbumDataRepository(AlbumDataRepository albumDataRepository) {
            this.albumDataRepository = albumDataRepository;
        }


        public ArrayList<Album> getAlbums() {
            return null;
        }
}
