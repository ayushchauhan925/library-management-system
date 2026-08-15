package com.library.management.service;

import com.library.management.dto.request.IssueBookRequest;
import com.library.management.dto.response.LoanResponse;
import com.library.management.entity.Book;
import com.library.management.entity.BookCopy;
import com.library.management.entity.Loan;
import com.library.management.entity.User;
import com.library.management.enums.BookStatus;
import com.library.management.enums.LoanStatus;
import com.library.management.enums.Role;
import com.library.management.exception.BookNotAvailableException;
import com.library.management.exception.LoanException;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.mapper.LoanMapper;
import com.library.management.repository.BookCopyRepository;
import com.library.management.repository.LoanRepository;
import com.library.management.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

    @Mock
    private LoanRepository loanRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BookCopyRepository bookCopyRepository;

    @Mock
    private LoanMapper loanMapper;

    @InjectMocks
    private LoanService loanService;

    private User user;
    private Book book;
    private BookCopy bookCopy;

    @BeforeEach
    void setUp() {
        user = new User("Jane Doe", "jane@example.com", "hashedpw", null, Role.MEMBER);
        user.setId(1L);

        book = new Book("Clean Code", "9780132350884", "desc", "Prentice Hall", null, "English", 464);
        book.setId(1L);

        bookCopy = new BookCopy(book, "BC-001", "A1", BookStatus.AVAILABLE);
        bookCopy.setId(1L);
    }

    @Test
    void issueBook_succeeds_whenCopyAvailableAndUnderLimit() {
        IssueBookRequest request = new IssueBookRequest(1L, 1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(bookCopyRepository.findById(1L)).thenReturn(Optional.of(bookCopy));
        when(loanRepository.countByUserIdAndStatus(1L, LoanStatus.ACTIVE)).thenReturn(0L);
        when(loanRepository.save(any(Loan.class))).thenAnswer(inv -> inv.getArgument(0));
        when(loanMapper.toResponse(any(Loan.class))).thenReturn(new LoanResponse());

        LoanResponse response = loanService.issueBook(request);

        assertThat(response).isNotNull();
        assertThat(bookCopy.getStatus()).isEqualTo(BookStatus.ISSUED);
    }

    @Test
    void issueBook_throwsBookNotAvailable_whenCopyNotAvailable() {
        bookCopy.setStatus(BookStatus.ISSUED);
        IssueBookRequest request = new IssueBookRequest(1L, 1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(bookCopyRepository.findById(1L)).thenReturn(Optional.of(bookCopy));

        assertThatThrownBy(() -> loanService.issueBook(request))
                .isInstanceOf(BookNotAvailableException.class);
    }

    @Test
    void issueBook_throwsLoanException_whenUserAtMaxActiveLoans() {
        IssueBookRequest request = new IssueBookRequest(1L, 1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(bookCopyRepository.findById(1L)).thenReturn(Optional.of(bookCopy));
        when(loanRepository.countByUserIdAndStatus(1L, LoanStatus.ACTIVE)).thenReturn(5L);

        assertThatThrownBy(() -> loanService.issueBook(request))
                .isInstanceOf(LoanException.class)
                .hasMessageContaining("maximum");
    }

    @Test
    void issueBook_throwsResourceNotFound_whenUserDoesNotExist() {
        IssueBookRequest request = new IssueBookRequest(99L, 1L);

        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> loanService.issueBook(request))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void returnBook_succeeds_andFreesCopy() {
        Loan loan = new Loan(user, bookCopy, java.time.LocalDate.now().minusDays(5), java.time.LocalDate.now().plusDays(9));
        loan.setId(1L);
        loan.setStatus(LoanStatus.ACTIVE);
        bookCopy.setStatus(BookStatus.ISSUED);

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));
        when(loanRepository.save(any(Loan.class))).thenAnswer(inv -> inv.getArgument(0));
        when(loanMapper.toResponse(any(Loan.class))).thenReturn(new LoanResponse());

        loanService.returnBook(1L);

        assertThat(loan.getStatus()).isEqualTo(LoanStatus.RETURNED);
        assertThat(bookCopy.getStatus()).isEqualTo(BookStatus.AVAILABLE);
    }

    @Test
    void returnBook_throwsLoanException_whenAlreadyReturned() {
        Loan loan = new Loan(user, bookCopy, java.time.LocalDate.now().minusDays(20), java.time.LocalDate.now().minusDays(6));
        loan.setId(1L);
        loan.setStatus(LoanStatus.RETURNED);

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        assertThatThrownBy(() -> loanService.returnBook(1L))
                .isInstanceOf(LoanException.class)
                .hasMessageContaining("already been returned");
    }
}