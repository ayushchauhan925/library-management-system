package com.library.management.mapper;

import com.library.management.dto.response.BookResponse;
import com.library.management.entity.Book;
import com.library.management.enums.BookStatus;
import com.library.management.repository.BookCopyRepository;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class BookMapper {

    private final AuthorMapper authorMapper;
    private final CategoryMapper categoryMapper;
    private final BookCopyRepository bookCopyRepository;

    public BookMapper(AuthorMapper authorMapper,
                       CategoryMapper categoryMapper,
                       BookCopyRepository bookCopyRepository) {
        this.authorMapper = authorMapper;
        this.categoryMapper = categoryMapper;
        this.bookCopyRepository = bookCopyRepository;
    }

    public BookResponse toResponse(Book book) {
        if (book == null) {
            return null;
        }

        int totalCopies = (int) bookCopyRepository.countByBookId(book.getId());
        int availableCopies = (int) bookCopyRepository
                .countByBookIdAndStatus(book.getId(), BookStatus.AVAILABLE);

        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setIsbn(book.getIsbn());
        response.setDescription(book.getDescription());
        response.setPublisher(book.getPublisher());
        response.setPublicationDate(book.getPublicationDate());
        response.setLanguage(book.getLanguage());
        response.setPageCount(book.getPageCount());
        response.setAuthors(book.getAuthors() == null ? null :
                book.getAuthors().stream()
                        .map(authorMapper::toResponse)
                        .collect(Collectors.toSet()));
        response.setCategories(book.getCategories() == null ? null :
                book.getCategories().stream()
                        .map(categoryMapper::toResponse)
                        .collect(Collectors.toSet()));
        response.setTotalCopies(totalCopies);
        response.setAvailableCopies(availableCopies);
        return response;
    }
}