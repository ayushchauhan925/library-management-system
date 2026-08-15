package com.library.management.validation;

import com.library.management.entity.Reservation;
import com.library.management.enums.BookStatus;
import com.library.management.exception.LoanException;
import com.library.management.repository.BookCopyRepository;
import org.springframework.stereotype.Component;

@Component
public class ReservationValidator {

    private final BookCopyRepository bookCopyRepository;

    public ReservationValidator(BookCopyRepository bookCopyRepository) {
        this.bookCopyRepository = bookCopyRepository;
    }

    public void validateReservationNeeded(Long bookId) {
        long availableCopies = bookCopyRepository.countByBookIdAndStatus(bookId, BookStatus.AVAILABLE);
        if (availableCopies > 0) {
            throw new LoanException("Book has available copies; reservation not needed");
        }
    }

    public void validateReservationActive(Reservation reservation) {
        if (reservation.isFulfilled() || reservation.isCancelled()) {
            throw new LoanException("Reservation is no longer active");
        }
    }

    public void validateReservationNotExpired(Reservation reservation) {
        if (reservation.getExpiresAt() != null
                && reservation.getExpiresAt().isBefore(java.time.LocalDateTime.now())) {
            throw new LoanException("Reservation has expired");
        }
    }
}