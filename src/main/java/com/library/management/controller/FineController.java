package com.library.management.controller;

import com.library.management.dto.response.FineResponse;
import com.library.management.service.FineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @PostMapping("/loan/{loanId}")
    public ResponseEntity<FineResponse> createFineForOverdueLoan(@PathVariable Long loanId) {
        return ResponseEntity.ok(fineService.createFineForOverdueLoan(loanId));
    }

    @PatchMapping("/{fineId}/pay")
    public ResponseEntity<FineResponse> payFine(@PathVariable Long fineId) {
        return ResponseEntity.ok(fineService.payFine(fineId));
    }

    @GetMapping("/user/{userId}/unpaid")
    public ResponseEntity<List<FineResponse>> getUnpaidFinesByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(fineService.getUnpaidFinesByUser(userId));
    }

    @GetMapping("/unpaid")
    public ResponseEntity<List<FineResponse>> getAllUnpaidFines() {
        return ResponseEntity.ok(fineService.getAllUnpaidFines());
    }
}