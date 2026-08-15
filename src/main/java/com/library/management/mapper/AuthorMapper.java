package com.library.management.mapper;

import com.library.management.dto.response.AuthorResponse;
import com.library.management.entity.Author;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper {

    public AuthorResponse toResponse(Author author) {
        if (author == null) {
            return null;
        }
        AuthorResponse response = new AuthorResponse();
        response.setId(author.getId());
        response.setName(author.getName());
        response.setBiography(author.getBiography());
        response.setDateOfBirth(author.getDateOfBirth());
        response.setNationality(author.getNationality());
        return response;
    }
}