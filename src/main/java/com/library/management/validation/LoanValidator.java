package com.library.management.validation;

import com.library.management.constants.LibraryConstants;
import com.library.management.entity.BookCopy;
import com.library.management.entity.Loan;
import com.library.management.enums.BookStatus;
import com.library.management.enums.LoanStatus;
import com.library.management.exception.BookNotAvailableException;
import com.library.management.exception.LoanException;
import com.library.management.repository.LoanRepository;
import org.springframework.stereotype.Component;

@Component
public class LoanValidator {

    private final LoanRepository loanRepository;

    public LoanValidator(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public void validateCopyAvailable(BookCopy bookCopy) {
        if (bookCopy.getStatus() != BookStatus.AVAILABLE) {
            throw BookNotAvailableException.forBook(bookCopy.getBook().getTitle());
        }
    }

    public void validateUserLoanLimit(Long userId) {
        long activeLoans = loanRepository.countByUserIdAndStatus(userId, LoanStatus.ACTIVE);
        if (activeLoans >= LibraryConstants.MAX_ACTIVE_LOANS_PER_USER) {
            throw new LoanException("User has reached the maximum of "
                    + LibraryConstants.MAX_ACTIVE_LOANS_PER_USER + " active loans");
        }
    }

    public void validateNotAlreadyReturned(Loan loan) {
        if (loan.getStatus() == LoanStatus.RETURNED) {
            throw new LoanException("This loan has already been returned");
        }
    }

    public void validateLoanIsOverdue(Loan loan) {
        if (!loan.getDueDate().isBefore(java.time.LocalDate.now())
                && loan.getStatus() != LoanStatus.OVERDUE) {
            throw new LoanException("This loan is not overdue");
        }
    }
}