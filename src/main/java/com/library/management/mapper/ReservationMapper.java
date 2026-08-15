package com.library.management.mapper;

import com.library.management.dto.response.ReservationResponse;
import com.library.management.entity.Reservation;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    public ReservationResponse toResponse(Reservation reservation) {
        if (reservation == null) {
            return null;
        }
        ReservationResponse response = new ReservationResponse();
        response.setId(reservation.getId());
        response.setUserId(reservation.getUser().getId());
        response.setUserFullName(reservation.getUser().getFullName());
        response.setBookId(reservation.getBook().getId());
        response.setBookTitle(reservation.getBook().getTitle());
        response.setReservedAt(reservation.getReservedAt());
        response.setExpiresAt(reservation.getExpiresAt());
        response.setFulfilled(reservation.isFulfilled());
        response.setCancelled(reservation.isCancelled());
        return response;
    }
}