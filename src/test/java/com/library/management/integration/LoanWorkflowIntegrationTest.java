package com.library.management.integration;

import com.library.management.dto.request.IssueBookRequest;
import com.library.management.dto.response.LoanResponse;
import com.library.management.entity.Book;
import com.library.management.entity.BookCopy;
import com.library.management.entity.User;
import com.library.management.enums.BookStatus;
import com.library.management.enums.LoanStatus;
import com.library.management.enums.Role;
import com.library.management.exception.BookNotAvailableException;
import com.library.management.repository.BookCopyRepository;
import com.library.management.repository.BookRepository;
import com.library.management.repository.UserRepository;
import com.library.management.service.LoanService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class LoanWorkflowIntegrationTest {

    @Autowired
    private LoanService loanService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookCopyRepository bookCopyRepository;

    private User user;
    private BookCopy bookCopy;

    @BeforeEach
    void setUp() {
        user = new User("Integration Tester", "integration@example.com", "hashedpw", null, Role.MEMBER);
        user = userRepository.save(user);

        Book book = new Book("Effective Java", "9780134685991", "desc", "Addison-Wesley", null, "English", 412);
        book = bookRepository.save(book);

        bookCopy = new BookCopy(book, "IT-COPY-001", "B2", BookStatus.AVAILABLE);
        bookCopy = bookCopyRepository.save(bookCopy);
    }

    @Test
    void fullLoanLifecycle_issueThenReturn_updatesStatusesCorrectly() {
        IssueBookRequest issueRequest = new IssueBookRequest(user.getId(), bookCopy.getId());

        LoanResponse issued = loanService.issueBook(issueRequest);

        assertThat(issued.getStatus()).isEqualTo(LoanStatus.ACTIVE);

        BookCopy afterIssue = bookCopyRepository.findById(bookCopy.getId()).orElseThrow();
        assertThat(afterIssue.getStatus()).isEqualTo(BookStatus.ISSUED);

        LoanResponse returned = loanService.returnBook(issued.getId());

        assertThat(returned.getStatus()).isEqualTo(LoanStatus.RETURNED);

        BookCopy afterReturn = bookCopyRepository.findById(bookCopy.getId()).orElseThrow();
        assertThat(afterReturn.getStatus()).isEqualTo(BookStatus.AVAILABLE);
    }

    @Test
    void issuingAlreadyIssuedCopy_throwsBookNotAvailableException() {
        IssueBookRequest firstIssue = new IssueBookRequest(user.getId(), bookCopy.getId());
        loanService.issueBook(firstIssue);

        User secondUser = new User("Second User", "second@example.com", "hashedpw", null, Role.MEMBER);
        secondUser = userRepository.save(secondUser);

        IssueBookRequest secondIssue = new IssueBookRequest(secondUser.getId(), bookCopy.getId());

        assertThatThrownBy(() -> loanService.issueBook(secondIssue))
                .isInstanceOf(BookNotAvailableException.class);
    }
}