package com.library.management.mapper;

import com.library.management.dto.response.BookCopyResponse;
import com.library.management.entity.BookCopy;
import org.springframework.stereotype.Component;

@Component
public class BookCopyMapper {

    public BookCopyResponse toResponse(BookCopy bookCopy) {
        if (bookCopy == null) {
            return null;
        }
        BookCopyResponse response = new BookCopyResponse();
        response.setId(bookCopy.getId());
        response.setBookId(bookCopy.getBook().getId());
        response.setBookTitle(bookCopy.getBook().getTitle());
        response.setBarcode(bookCopy.getBarcode());
        response.setShelfLocation(bookCopy.getShelfLocation());
        response.setStatus(bookCopy.getStatus().name());
        return response;
    }
}