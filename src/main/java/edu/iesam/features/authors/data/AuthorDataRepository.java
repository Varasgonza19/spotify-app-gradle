package edu.iesam.features.authors.data;

import edu.iesam.features.authors.domain.Author;
import edu.iesam.features.authors.domain.AuthorRepository;

import java.util.ArrayList;

public class AuthorDataRepository implements AuthorRepository {


    private AuthorDataRepository authorDataRepository;

    public AuthorDataRepository(AuthorMemLocalDataSource authorMemLocalDataSource, AuthorApiLocalDataSource authorApiLocalDataSource) {
    }

    public void setAuthorDataRepository(AuthorDataRepository authorDataRepository) {
        this.authorDataRepository = authorDataRepository;
    }

    @Override
    public ArrayList<Author> getAuthors() {
        return null;
    }
}
