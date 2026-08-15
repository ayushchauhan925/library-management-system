package com.library.management.repository;

import com.library.management.entity.Fine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FineRepository extends JpaRepository<Fine, Long> {

    Optional<Fine> findByLoanId(Long loanId);

    List<Fine> findByPaidFalse();

    @Query("SELECT f FROM Fine f WHERE f.loan.user.id = :userId AND f.paid = false")
    List<Fine> findUnpaidFinesByUserId(@Param("userId") Long userId);
}