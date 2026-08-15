package com.library.management.mapper;

import com.library.management.dto.response.LoanResponse;
import com.library.management.entity.Loan;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    public LoanResponse toResponse(Loan loan) {
        if (loan == null) {
            return null;
        }
        LoanResponse response = new LoanResponse();
        response.setId(loan.getId());
        response.setUserId(loan.getUser().getId());
        response.setUserFullName(loan.getUser().getFullName());
        response.setBookCopyId(loan.getBookCopy().getId());
        response.setBookTitle(loan.getBookCopy().getBook().getTitle());
        response.setBarcode(loan.getBookCopy().getBarcode());
        response.setIssueDate(loan.getIssueDate());
        response.setDueDate(loan.getDueDate());
        response.setReturnDate(loan.getReturnDate());
        response.setStatus(loan.getStatus());
        return response;
    }
}