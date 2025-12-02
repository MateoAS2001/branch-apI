package com.example.branchapi.service;

import com.example.branchapi.exception.ResourceNotFoundException;
import com.example.branchapi.model.Branch;
import com.example.branchapi.repository.BranchRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchService {
    private final BranchRepository repo;

    public BranchService(BranchRepository repo) {
        this.repo = repo;
    }

    public Branch create(Branch branch) {
        return repo.save(branch);
    }

    public List<Branch> getAll() {
        return repo.findAll();
    }

    public Branch getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id " + id));
    }

    public Branch update(Long id, Branch updated) {
        Branch existing = getById(id);
        existing.setCode(updated.getCode());
        existing.setName(updated.getName());
        existing.setCity(updated.getCity());
        existing.setAddress(updated.getAddress());
        existing.setPhone(updated.getPhone());
        existing.setStatus(updated.getStatus());
        return repo.save(existing);
    }

    public void delete(Long id) {
        Branch existing = getById(id);
        repo.delete(existing);
    }
}
