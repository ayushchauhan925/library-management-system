package com.library.management.dto.response;

import java.time.LocalDate;

public class AuthorResponse {

    private Long id;
    private String name;
    private String biography;
    private LocalDate dateOfBirth;
    private String nationality;

    public AuthorResponse() {
    }

    public AuthorResponse(Long id, String name, String biography, LocalDate dateOfBirth, String nationality) {
        this.id = id;
        this.name = name;
        this.biography = biography;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
}