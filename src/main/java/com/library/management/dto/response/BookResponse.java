package com.library.management.dto.response;

import java.time.LocalDate;
import java.util.Set;

public class BookResponse {

    private Long id;
    private String title;
    private String isbn;
    private String description;
    private String publisher;
    private LocalDate publicationDate;
    private String language;
    private Integer pageCount;
    private Set<AuthorResponse> authors;
    private Set<CategoryResponse> categories;
    private int totalCopies;
    private int availableCopies;

    public BookResponse() {
    }

    public BookResponse(Long id, String title, String isbn, String description, String publisher,
                         LocalDate publicationDate, String language, Integer pageCount,
                         Set<AuthorResponse> authors, Set<CategoryResponse> categories,
                         int totalCopies, int availableCopies) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.description = description;
        this.publisher = publisher;
        this.publicationDate = publicationDate;
        this.language = language;
        this.pageCount = pageCount;
        this.authors = authors;
        this.categories = categories;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }

    public Set<AuthorResponse> getAuthors() {
        return authors;
    }

    public void setAuthors(Set<AuthorResponse> authors) {
        this.authors = authors;
    }

    public Set<CategoryResponse> getCategories() {
        return categories;
    }

    public void setCategories(Set<CategoryResponse> categories) {
        this.categories = categories;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }
}