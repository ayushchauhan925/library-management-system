package com.library.management.repository;

import com.library.management.entity.BookCopy;
import com.library.management.enums.BookStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookCopyRepository extends JpaRepository<BookCopy, Long> {

    Optional<BookCopy> findByBarcode(String barcode);

    List<BookCopy> findByBookId(Long bookId);

    List<BookCopy> findByBookIdAndStatus(Long bookId, BookStatus status);

    long countByBookId(Long bookId);

    long countByBookIdAndStatus(Long bookId, BookStatus status);
}