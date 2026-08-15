package com.library.management.service;

import com.library.management.dto.request.CreateBookRequest;
import com.library.management.dto.response.BookResponse;
import com.library.management.entity.Author;
import com.library.management.entity.Book;
import com.library.management.entity.BookCopy;
import com.library.management.entity.Category;
import com.library.management.enums.BookStatus;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.mapper.BookMapper;
import com.library.management.repository.AuthorRepository;
import com.library.management.repository.BookCopyRepository;
import com.library.management.repository.BookRepository;
import com.library.management.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final BookCopyRepository bookCopyRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository,
                        AuthorRepository authorRepository,
                        CategoryRepository categoryRepository,
                        BookCopyRepository bookCopyRepository,
                        BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
        this.bookCopyRepository = bookCopyRepository;
        this.bookMapper = bookMapper;
    }

    @Transactional
    public BookResponse createBook(CreateBookRequest request) {
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new IllegalArgumentException("Book already exists with ISBN: " + request.getIsbn());
        }

        Set<Author> authors = new HashSet<>();
        for (Long authorId : request.getAuthorIds()) {
            authors.add(authorRepository.findById(authorId)
                    .orElseThrow(() -> new ResourceNotFoundException("Author", authorId)));
        }

        Set<Category> categories = new HashSet<>();
        for (Long categoryId : request.getCategoryIds()) {
            categories.add(categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new ResourceNotFoundException("Category", categoryId)));
        }

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setDescription(request.getDescription());
        book.setPublisher(request.getPublisher());
        book.setPublicationDate(request.getPublicationDate());
        book.setLanguage(request.getLanguage());
        book.setPageCount(request.getPageCount());
        book.setAuthors(authors);
        book.setCategories(categories);

        Book savedBook = bookRepository.save(book);

        for (int i = 0; i < request.getNumberOfCopies(); i++) {
            BookCopy copy = new BookCopy();
            copy.setBook(savedBook);
            copy.setBarcode(generateBarcode(savedBook.getIsbn(), i));
            copy.setStatus(BookStatus.AVAILABLE);
            bookCopyRepository.save(copy);
        }

        return bookMapper.toResponse(savedBook);
    }

    @Transactional(readOnly = true)
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
        return bookMapper.toResponse(book);
    }

    @Transactional(readOnly = true)
    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<BookResponse> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book", id);
        }
        bookRepository.deleteById(id);
    }

    private String generateBarcode(String isbn, int index) {
        return isbn + "-" + (index + 1) + "-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}