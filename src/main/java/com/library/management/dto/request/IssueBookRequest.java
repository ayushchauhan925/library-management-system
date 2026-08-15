package com.library.management.dto.request;

import jakarta.validation.constraints.NotNull;

public class IssueBookRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Book copy ID is required")
    private Long bookCopyId;

    public IssueBookRequest() {
    }

    public IssueBookRequest(Long userId, Long bookCopyId) {
        this.userId = userId;
        this.bookCopyId = bookCopyId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getBookCopyId() {
        return bookCopyId;
    }

    public void setBookCopyId(Long bookCopyId) {
        this.bookCopyId = bookCopyId;
    }
}