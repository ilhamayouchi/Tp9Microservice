package com.example.compte;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
@CrossOrigin(origins = "http://localhost:3000")
public class CompteController {

    private final CompteRepository repository;

    public CompteController(CompteRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Compte> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Compte> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Compte create(@RequestBody Compte compte) {
        return repository.save(compte);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Compte> update(@PathVariable Long id, @RequestBody Compte compte) {
        return repository.findById(id).map(existing -> {
            existing.setSolde(compte.getSolde());
            existing.setDateCreation(compte.getDateCreation());
            existing.setType(compte.getType());
            return ResponseEntity.ok(repository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
