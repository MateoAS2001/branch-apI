package com.example.branchapi.controller;

import com.example.branchapi.model.Branch;
import com.example.branchapi.service.BranchService;
import com.example.branchapi.exception.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

    @Autowired
    private BranchService service;

    // LISTAR TODOS
    @GetMapping
    public ResponseEntity<List<Branch>> list() {
        return ResponseEntity.ok(service.getAll());
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            Branch branch = service.getById(id);
            return ResponseEntity.ok(branch);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    // CREAR
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Branch branch) {
        Branch branchDB = service.create(branch);
        return ResponseEntity.status(HttpStatus.CREATED).body(branchDB);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Branch branch) {
        try {
            Branch branchUpdated = service.update(id, branch);
            return ResponseEntity.ok(branchUpdated);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
}
