package edu.iesam.features.authors.domain;

public class Author {
   private String name;
   private String surname;
   private String nacionality;
   private String id;
   private String bornDate;

    public Author(String name, String surname, String nacionality, String id, String bornDate) {
        this.name = name;
        this.surname = surname;
        this.nacionality = nacionality;
        this.id = id;
        this.bornDate = bornDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getNacionality() {
        return nacionality;
    }

    public void setNacionality(String nacionality) {
        this.nacionality = nacionality;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBornDate() {
        return bornDate;
    }

    public void setBornDate(String bornDate) {
        this.bornDate = bornDate;
    }
}
