package com.library.management.service;

import com.library.management.constants.LibraryConstants;
import com.library.management.dto.request.CreateReservationRequest;
import com.library.management.dto.response.ReservationResponse;
import com.library.management.entity.Book;
import com.library.management.entity.Reservation;
import com.library.management.entity.User;
import com.library.management.enums.BookStatus;
import com.library.management.exception.LoanException;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.mapper.ReservationMapper;
import com.library.management.repository.BookCopyRepository;
import com.library.management.repository.BookRepository;
import com.library.management.repository.ReservationRepository;
import com.library.management.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final BookCopyRepository bookCopyRepository;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository,
                               UserRepository userRepository,
                               BookRepository bookRepository,
                               BookCopyRepository bookCopyRepository,
                               ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.bookCopyRepository = bookCopyRepository;
        this.reservationMapper = reservationMapper;
    }

    @Transactional
    public ReservationResponse createReservation(CreateReservationRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", request.getUserId()));

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book", request.getBookId()));

        long availableCopies = bookCopyRepository.countByBookIdAndStatus(book.getId(), BookStatus.AVAILABLE);
        if (availableCopies > 0) {
            throw new LoanException("Book has available copies; reservation not needed");
        }

        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setBook(book);
        reservation.setExpiresAt(LocalDateTime.now().plusDays(LibraryConstants.RESERVATION_VALID_DAYS));

        Reservation saved = reservationRepository.save(reservation);
        return reservationMapper.toResponse(saved);
    }

    @Transactional
    public ReservationResponse fulfillReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));

        if (reservation.isFulfilled() || reservation.isCancelled()) {
            throw new LoanException("Reservation is no longer active");
        }

        reservation.setFulfilled(true);
        Reservation saved = reservationRepository.save(reservation);
        return reservationMapper.toResponse(saved);
    }

    @Transactional
    public ReservationResponse cancelReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));

        reservation.setCancelled(true);
        Reservation saved = reservationRepository.save(reservation);
        return reservationMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ReservationResponse> getReservationsByUser(Long userId) {
        return reservationRepository.findByUserId(userId).stream()
                .map(reservationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ReservationResponse> getActiveReservationsByBook(Long bookId) {
        return reservationRepository.findByBookIdAndFulfilledFalseAndCancelledFalse(bookId).stream()
                .map(reservationMapper::toResponse)
                .collect(Collectors.toList());
    }
}