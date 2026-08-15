package com.library.management.constants;

import java.math.BigDecimal;

public final class LibraryConstants {

    private LibraryConstants() {
        // Prevent instantiation
    }

    // Loan rules
    public static final int LOAN_PERIOD_DAYS = 14;
    public static final int MAX_ACTIVE_LOANS_PER_USER = 5;

    // Fine rules
    public static final BigDecimal FINE_PER_DAY = new BigDecimal("5.00");

    // Reservation rules
    public static final int RESERVATION_VALID_DAYS = 3;

    // Pagination defaults
    public static final int DEFAULT_PAGE_SIZE = 20;
    public static final int MAX_PAGE_SIZE = 100;
}