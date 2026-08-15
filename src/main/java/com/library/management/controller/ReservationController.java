package com.library.management.controller;

import com.library.management.dto.request.CreateReservationRequest;
import com.library.management.dto.response.ReservationResponse;
import com.library.management.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public ResponseEntity<ReservationResponse> createReservation(
            @Valid @RequestBody CreateReservationRequest request) {
        return ResponseEntity.ok(reservationService.createReservation(request));
    }

    @PatchMapping("/{id}/fulfill")
    public ResponseEntity<ReservationResponse> fulfillReservation(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.fulfillReservation(id));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<ReservationResponse> cancelReservation(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.cancelReservation(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReservationResponse>> getReservationsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(reservationService.getReservationsByUser(userId));
    }

    @GetMapping("/book/{bookId}/active")
    public ResponseEntity<List<ReservationResponse>> getActiveReservationsByBook(@PathVariable Long bookId) {
        return ResponseEntity.ok(reservationService.getActiveReservationsByBook(bookId));
    }
}