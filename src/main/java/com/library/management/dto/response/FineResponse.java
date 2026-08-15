package com.library.management.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public class FineResponse {

    private Long id;
    private Long loanId;
    private String bookTitle;
    private BigDecimal amount;
    private boolean paid;
    private LocalDate paidDate;
    private String reason;

    public FineResponse() {
    }

    public FineResponse(Long id, Long loanId, String bookTitle, BigDecimal amount,
                         boolean paid, LocalDate paidDate, String reason) {
        this.id = id;
        this.loanId = loanId;
        this.bookTitle = bookTitle;
        this.amount = amount;
        this.paid = paid;
        this.paidDate = paidDate;
        this.reason = reason;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public LocalDate getPaidDate() {
        return paidDate;
    }

    public void setPaidDate(LocalDate paidDate) {
        this.paidDate = paidDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}