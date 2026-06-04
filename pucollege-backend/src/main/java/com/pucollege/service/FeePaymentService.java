package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.FeePayment;
import com.pucollege.repository.FeePaymentRepository;

@Service
public class FeePaymentService {

    @Autowired
    private FeePaymentRepository repository;

    public FeePayment saveFeePayment(
            FeePayment feePayment) {

        return repository.save(feePayment);
    }

    public List<FeePayment> getAllFeePayments() {

        return repository.findAll();
    }

    public FeePayment getFeePaymentById(Long id) {

        return repository.findById(id).orElse(null);
    }

    public void deleteFeePayment(Long id) {

        repository.deleteById(id);
    }
}