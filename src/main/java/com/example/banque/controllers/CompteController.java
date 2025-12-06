package com.example.banque.controllers;

import com.example.banque.dto.CompteDTO;
import com.example.banque.services.CompteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/comptes")
public class CompteController {

    private final CompteService service;

    public CompteController(CompteService service) {
        this.service = service;
    }

    @GetMapping
    public List<CompteDTO> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompteDTO> get(@PathVariable Long id) {
        CompteDTO dto = service.findById(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<CompteDTO> create(@RequestBody CompteDTO dto) {
        CompteDTO created = service.create(dto);
        return ResponseEntity.created(URI.create("/api/comptes/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompteDTO> update(@PathVariable Long id, @RequestBody CompteDTO dto) {
        CompteDTO updated = service.update(id, dto);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
