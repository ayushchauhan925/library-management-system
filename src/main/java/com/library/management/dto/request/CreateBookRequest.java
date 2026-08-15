package com.library.management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.util.Set;

public class CreateBookRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "ISBN is required")
    private String isbn;

    private String description;

    private String publisher;

    private LocalDate publicationDate;

    private String language;

    @Positive(message = "Page count must be positive")
    private Integer pageCount;

    @NotEmpty(message = "At least one author is required")
    private Set<Long> authorIds;

    @NotEmpty(message = "At least one category is required")
    private Set<Long> categoryIds;

    @NotNull(message = "Number of copies is required")
    @Positive(message = "Number of copies must be positive")
    private Integer numberOfCopies;

    public CreateBookRequest() {
    }

    public CreateBookRequest(String title, String isbn, String description, String publisher,
                              LocalDate publicationDate, String language, Integer pageCount,
                              Set<Long> authorIds, Set<Long> categoryIds, Integer numberOfCopies) {
        this.title = title;
        this.isbn = isbn;
        this.description = description;
        this.publisher = publisher;
        this.publicationDate = publicationDate;
        this.language = language;
        this.pageCount = pageCount;
        this.authorIds = authorIds;
        this.categoryIds = categoryIds;
        this.numberOfCopies = numberOfCopies;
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

    public Set<Long> getAuthorIds() {
        return authorIds;
    }

    public void setAuthorIds(Set<Long> authorIds) {
        this.authorIds = authorIds;
    }

    public Set<Long> getCategoryIds() {
        return categoryIds;
    }

    public void setCategoryIds(Set<Long> categoryIds) {
        this.categoryIds = categoryIds;
    }

    public Integer getNumberOfCopies() {
        return numberOfCopies;
    }

    public void setNumberOfCopies(Integer numberOfCopies) {
        this.numberOfCopies = numberOfCopies;
    }
}