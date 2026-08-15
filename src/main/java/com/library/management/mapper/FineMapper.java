package com.library.management.mapper;

import com.library.management.dto.response.FineResponse;
import com.library.management.entity.Fine;
import org.springframework.stereotype.Component;

@Component
public class FineMapper {

    public FineResponse toResponse(Fine fine) {
        if (fine == null) {
            return null;
        }
        FineResponse response = new FineResponse();
        response.setId(fine.getId());
        response.setLoanId(fine.getLoan().getId());
        response.setBookTitle(fine.getLoan().getBookCopy().getBook().getTitle());
        response.setAmount(fine.getAmount());
        response.setPaid(fine.isPaid());
        response.setPaidDate(fine.getPaidDate());
        response.setReason(fine.getReason());
        return response;
    }
}