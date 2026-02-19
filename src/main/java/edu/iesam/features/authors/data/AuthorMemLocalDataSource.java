package edu.iesam.features.authors.data;

import edu.iesam.features.authors.domain.Author;

import java.util.ArrayList;

public class AuthorMemLocalDataSource {
    public ArrayList<Author> authorsMemStorage = new ArrayList<>();

    public AuthorMemLocalDataSource() {
        initData();
    }


    private void initData(){
        Author author1 = new Author("Melendi","MemGarcía","Española","1","10/07/1989");
        authorsMemStorage.add(author1);

        Author author2 = new Author("Paco","MemPerez","Española","2","13/05/1979");
        authorsMemStorage.add(author2);
    }


    public ArrayList<Author> findAll(){
        return authorsMemStorage;
    }

    public void save(Author author){
        authorsMemStorage.add(author);
    }

}
