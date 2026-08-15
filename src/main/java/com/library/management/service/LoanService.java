package com.library.management.service;

import com.library.management.constants.LibraryConstants;
import com.library.management.dto.request.IssueBookRequest;
import com.library.management.dto.response.LoanResponse;
import com.library.management.entity.BookCopy;
import com.library.management.entity.Loan;
import com.library.management.entity.User;
import com.library.management.enums.BookStatus;
import com.library.management.enums.LoanStatus;
import com.library.management.exception.BookNotAvailableException;
import com.library.management.exception.LoanException;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.mapper.LoanMapper;
import com.library.management.repository.BookCopyRepository;
import com.library.management.repository.LoanRepository;
import com.library.management.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;
    private final BookCopyRepository bookCopyRepository;
    private final LoanMapper loanMapper;

    public LoanService(LoanRepository loanRepository,
                        UserRepository userRepository,
                        BookCopyRepository bookCopyRepository,
                        LoanMapper loanMapper) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
        this.bookCopyRepository = bookCopyRepository;
        this.loanMapper = loanMapper;
    }

    @Transactional
    public LoanResponse issueBook(IssueBookRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", request.getUserId()));

        BookCopy bookCopy = bookCopyRepository.findById(request.getBookCopyId())
                .orElseThrow(() -> new ResourceNotFoundException("BookCopy", request.getBookCopyId()));

        if (bookCopy.getStatus() != BookStatus.AVAILABLE) {
            throw BookNotAvailableException.forBook(bookCopy.getBook().getTitle());
        }

        long activeLoans = loanRepository.countByUserIdAndStatus(user.getId(), LoanStatus.ACTIVE);
        if (activeLoans >= LibraryConstants.MAX_ACTIVE_LOANS_PER_USER) {
            throw new LoanException("User has reached the maximum of "
                    + LibraryConstants.MAX_ACTIVE_LOANS_PER_USER + " active loans");
        }

        Loan loan = new Loan();
        loan.setUser(user);
        loan.setBookCopy(bookCopy);
        loan.setIssueDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(LibraryConstants.LOAN_PERIOD_DAYS));
        loan.setStatus(LoanStatus.ACTIVE);

        bookCopy.setStatus(BookStatus.ISSUED);
        bookCopyRepository.save(bookCopy);

        Loan saved = loanRepository.save(loan);
        return loanMapper.toResponse(saved);
    }

    @Transactional
    public LoanResponse returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", loanId));

        if (loan.getStatus() == LoanStatus.RETURNED) {
            throw new LoanException("This loan has already been returned");
        }

        loan.setReturnDate(LocalDate.now());
        loan.setStatus(LoanStatus.RETURNED);

        BookCopy bookCopy = loan.getBookCopy();
        bookCopy.setStatus(BookStatus.AVAILABLE);
        bookCopyRepository.save(bookCopy);

        Loan saved = loanRepository.save(loan);
        return loanMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public LoanResponse getLoanById(Long id) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", id));
        return loanMapper.toResponse(loan);
    }

    @Transactional(readOnly = true)
    public List<LoanResponse> getLoansByUser(Long userId) {
        return loanRepository.findByUserId(userId).stream()
                .map(loanMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<LoanResponse> getAllActiveLoans() {
        return loanRepository.findByStatus(LoanStatus.ACTIVE).stream()
                .map(loanMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<LoanResponse> getOverdueLoans() {
        return loanRepository.findOverdueLoans(LocalDate.now()).stream()
                .map(loanMapper::toResponse)
                .collect(Collectors.toList());
    }
}