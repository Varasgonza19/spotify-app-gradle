package edu.iesam.features.authors.data;

import edu.iesam.features.authors.domain.Author;

import java.util.ArrayList;

public class AuthorApiLocalDataSource {
    public ArrayList<Author> authorsApiStorage = new ArrayList<>();

    public AuthorApiLocalDataSource() {
        initData();
    }


    private void initData(){
        Author author1 = new Author("Melendi","ApiGarcía","Española","1","10/07/1989");
        authorsApiStorage.add(author1);

        Author author2 = new Author("Paco","ApiPerez","Española","2","13/05/1979");
        authorsApiStorage.add(author2);
    }


    public ArrayList<Author> findAll(){
        return authorsApiStorage;
    }

}
