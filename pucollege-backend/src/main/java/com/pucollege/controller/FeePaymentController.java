package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.FeePayment;
import com.pucollege.service.FeePaymentService;

@RestController
@RequestMapping("/api/fee-payments")
@CrossOrigin("*")
public class FeePaymentController {

    @Autowired
    private FeePaymentService service;

    @PostMapping
    public FeePayment createFeePayment(
            @RequestBody FeePayment feePayment) {

        return service.saveFeePayment(feePayment);
    }

    @GetMapping
    public List<FeePayment> getFeePayments() {

        return service.getAllFeePayments();
    }

    @GetMapping("/{id}")
    public FeePayment getFeePayment(
            @PathVariable Long id) {

        return service.getFeePaymentById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteFeePayment(
            @PathVariable Long id) {

        service.deleteFeePayment(id);

        return "Fee Payment deleted successfully";
    }
}