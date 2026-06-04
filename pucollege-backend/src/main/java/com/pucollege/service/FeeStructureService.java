package com.pucollege.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pucollege.entity.FeeStructure;
import com.pucollege.repository.FeeStructureRepository;

@Service
public class FeeStructureService {

    @Autowired
    private FeeStructureRepository repository;

    public FeeStructure saveFeeStructure(
            FeeStructure feeStructure) {

        return repository.save(feeStructure);
    }

    public List<FeeStructure> getAllFeeStructures() {

        return repository.findAll();
    }

    public FeeStructure getFeeStructureById(Long id) {

        return repository.findById(id).orElse(null);
    }

    public void deleteFeeStructure(Long id) {

        repository.deleteById(id);
    }
}