package com.pucollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pucollege.entity.FeePayment;

public interface FeePaymentRepository
        extends JpaRepository<FeePayment, Long> {

}