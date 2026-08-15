package com.library.management.service;

import com.library.management.dto.response.BookCopyResponse;
import com.library.management.entity.Book;
import com.library.management.entity.BookCopy;
import com.library.management.enums.BookStatus;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.mapper.BookCopyMapper;
import com.library.management.repository.BookCopyRepository;
import com.library.management.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookCopyService {

    private final BookCopyRepository bookCopyRepository;
    private final BookRepository bookRepository;
    private final BookCopyMapper bookCopyMapper;

    public BookCopyService(BookCopyRepository bookCopyRepository,
                            BookRepository bookRepository,
                            BookCopyMapper bookCopyMapper) {
        this.bookCopyRepository = bookCopyRepository;
        this.bookRepository = bookRepository;
        this.bookCopyMapper = bookCopyMapper;
    }

    @Transactional
    public BookCopyResponse addCopy(Long bookId, String shelfLocation) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book", bookId));

        BookCopy copy = new BookCopy();
        copy.setBook(book);
        copy.setBarcode(book.getIsbn() + "-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        copy.setShelfLocation(shelfLocation);
        copy.setStatus(BookStatus.AVAILABLE);

        BookCopy saved = bookCopyRepository.save(copy);
        return bookCopyMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<BookCopyResponse> getCopiesByBook(Long bookId) {
        return bookCopyRepository.findByBookId(bookId).stream()
                .map(bookCopyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public BookCopyResponse updateStatus(Long copyId, BookStatus status) {
        BookCopy copy = bookCopyRepository.findById(copyId)
                .orElseThrow(() -> new ResourceNotFoundException("BookCopy", copyId));
        copy.setStatus(status);
        BookCopy saved = bookCopyRepository.save(copy);
        return bookCopyMapper.toResponse(saved);
    }

    public void deleteCopy(Long copyId) {
        if (!bookCopyRepository.existsById(copyId)) {
            throw new ResourceNotFoundException("BookCopy", copyId);
        }
        bookCopyRepository.deleteById(copyId);
    }
}