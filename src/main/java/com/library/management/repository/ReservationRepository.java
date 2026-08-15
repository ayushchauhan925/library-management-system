package com.library.management.repository;

import com.library.management.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUserId(Long userId);

    List<Reservation> findByBookId(Long bookId);

    List<Reservation> findByBookIdAndFulfilledFalseAndCancelledFalse(Long bookId);

    List<Reservation> findByUserIdAndFulfilledFalseAndCancelledFalse(Long userId);
}