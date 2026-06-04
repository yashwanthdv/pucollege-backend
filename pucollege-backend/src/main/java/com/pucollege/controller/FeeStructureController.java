package com.pucollege.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.entity.FeeStructure;
import com.pucollege.service.FeeStructureService;

@RestController
@RequestMapping("/api/fee-structures")
@CrossOrigin("*")
public class FeeStructureController {

    @Autowired
    private FeeStructureService service;

    @PostMapping
    public FeeStructure createFeeStructure(
            @RequestBody FeeStructure feeStructure) {

        return service.saveFeeStructure(feeStructure);
    }

    @GetMapping
    public List<FeeStructure> getFeeStructures() {

        return service.getAllFeeStructures();
    }

    @GetMapping("/{id}")
    public FeeStructure getFeeStructureById(
            @PathVariable Long id) {

        return service.getFeeStructureById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteFeeStructure(
            @PathVariable Long id) {

        service.deleteFeeStructure(id);

        return "Fee Structure deleted successfully";
    }
}