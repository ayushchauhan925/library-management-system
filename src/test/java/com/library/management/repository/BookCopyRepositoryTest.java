package com.library.management.repository;

import com.library.management.entity.Book;
import com.library.management.entity.BookCopy;
import com.library.management.enums.BookStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class BookCopyRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookCopyRepository bookCopyRepository;

    private Book book;

    @BeforeEach
    void setUp() {
        bookCopyRepository.deleteAll();
        bookRepository.deleteAll();

        book = new Book("Clean Code", "9780132350884", "desc", "Prentice Hall", null, "English", 464);
        book = bookRepository.save(book);

        BookCopy copy1 = new BookCopy(book, "BC-001", "A1", BookStatus.AVAILABLE);
        BookCopy copy2 = new BookCopy(book, "BC-002", "A1", BookStatus.AVAILABLE);
        BookCopy copy3 = new BookCopy(book, "BC-003", "A1", BookStatus.ISSUED);
        bookCopyRepository.save(copy1);
        bookCopyRepository.save(copy2);
        bookCopyRepository.save(copy3);
    }

    @Test
    void countByBookIdAndStatus_returnsCorrectAvailableCount() {
        long available = bookCopyRepository.countByBookIdAndStatus(book.getId(), BookStatus.AVAILABLE);

        assertThat(available).isEqualTo(2);
    }

    @Test
    void countByBookIdAndStatus_returnsCorrectIssuedCount() {
        long issued = bookCopyRepository.countByBookIdAndStatus(book.getId(), BookStatus.ISSUED);

        assertThat(issued).isEqualTo(1);
    }

    @Test
    void findByBarcode_returnsCorrectCopy() {
        assertThat(bookCopyRepository.findByBarcode("BC-001")).isPresent();
    }
}