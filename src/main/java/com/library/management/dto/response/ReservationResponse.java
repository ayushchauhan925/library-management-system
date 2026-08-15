package com.library.management.dto.response;

import java.time.LocalDateTime;

public class ReservationResponse {

    private Long id;
    private Long userId;
    private String userFullName;
    private Long bookId;
    private String bookTitle;
    private LocalDateTime reservedAt;
    private LocalDateTime expiresAt;
    private boolean fulfilled;
    private boolean cancelled;

    public ReservationResponse() {
    }

    public ReservationResponse(Long id, Long userId, String userFullName, Long bookId, String bookTitle,
                                LocalDateTime reservedAt, LocalDateTime expiresAt,
                                boolean fulfilled, boolean cancelled) {
        this.id = id;
        this.userId = userId;
        this.userFullName = userFullName;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.reservedAt = reservedAt;
        this.expiresAt = expiresAt;
        this.fulfilled = fulfilled;
        this.cancelled = cancelled;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public LocalDateTime getReservedAt() {
        return reservedAt;
    }

    public void setReservedAt(LocalDateTime reservedAt) {
        this.reservedAt = reservedAt;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isFulfilled() {
        return fulfilled;
    }

    public void setFulfilled(boolean fulfilled) {
        this.fulfilled = fulfilled;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
}