package edu.iesam.features.authors.presentation;

import edu.iesam.features.authors.data.AuthorApiLocalDataSource;
import edu.iesam.features.authors.data.AuthorDataRepository;
import edu.iesam.features.authors.data.AuthorMemLocalDataSource;
import edu.iesam.features.authors.domain.Author;
import edu.iesam.features.authors.domain.GetAuthorUseCase;

import java.util.ArrayList;

public class AuthorView {

    public static void printAuthors(){
        GetAuthorUseCase getAuthorUseCase = new GetAuthorUseCase(new AuthorDataRepository(new AuthorMemLocalDataSource(),new AuthorApiLocalDataSource()));
        ArrayList<Author> AuhtorList = getAuthorUseCase.execute();
        System.out.println(AuhtorList);
    }
}
