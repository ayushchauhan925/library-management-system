package com.library.management.service;

import com.library.management.constants.LibraryConstants;
import com.library.management.dto.response.FineResponse;
import com.library.management.entity.Fine;
import com.library.management.entity.Loan;
import com.library.management.exception.LoanException;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.mapper.FineMapper;
import com.library.management.repository.FineRepository;
import com.library.management.repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FineService {

    private final FineRepository fineRepository;
    private final LoanRepository loanRepository;
    private final FineMapper fineMapper;

    public FineService(FineRepository fineRepository, LoanRepository loanRepository, FineMapper fineMapper) {
        this.fineRepository = fineRepository;
        this.loanRepository = loanRepository;
        this.fineMapper = fineMapper;
    }

    @Transactional
    public FineResponse createFineForOverdueLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", loanId));

        if (fineRepository.findByLoanId(loanId).isPresent()) {
            throw new LoanException("A fine already exists for this loan");
        }

        LocalDate compareDate = loan.getReturnDate() != null ? loan.getReturnDate() : LocalDate.now();
        long daysLate = ChronoUnit.DAYS.between(loan.getDueDate(), compareDate);

        if (daysLate <= 0) {
            throw new LoanException("This loan is not overdue");
        }

        BigDecimal amount = LibraryConstants.FINE_PER_DAY.multiply(BigDecimal.valueOf(daysLate));

        Fine fine = new Fine();
        fine.setLoan(loan);
        fine.setAmount(amount);
        fine.setReason("Overdue by " + daysLate + " day(s)");

        Fine saved = fineRepository.save(fine);
        return fineMapper.toResponse(saved);
    }

    @Transactional
    public FineResponse payFine(Long fineId) {
        Fine fine = fineRepository.findById(fineId)
                .orElseThrow(() -> new ResourceNotFoundException("Fine", fineId));

        if (fine.isPaid()) {
            throw new LoanException("This fine has already been paid");
        }

        fine.setPaid(true);
        fine.setPaidDate(LocalDate.now());

        Fine saved = fineRepository.save(fine);
        return fineMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<FineResponse> getUnpaidFinesByUser(Long userId) {
        return fineRepository.findUnpaidFinesByUserId(userId).stream()
                .map(fineMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<FineResponse> getAllUnpaidFines() {
        return fineRepository.findByPaidFalse().stream()
                .map(fineMapper::toResponse)
                .collect(Collectors.toList());
    }
}