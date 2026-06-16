package com.projeto.lojacamisas.controller;

import com.projeto.lojacamisas.domain.Camisa;
import com.projeto.lojacamisas.repository.CamisaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/camisas")
public class CamisaController {

    private final CamisaRepository repository;

    public CamisaController(CamisaRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Camisa> criar(@RequestBody Camisa camisa) {
        return new ResponseEntity<>(repository.save(camisa), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Camisa>> listarTodas() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Camisa> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Camisa> atualizar(@PathVariable Long id, @RequestBody Camisa camisa) {
        return repository.findById(id)
                .map(cam -> {
                    cam.setTime(camisa.getTime());
                    cam.setModelo(camisa.getModelo());
                    cam.setPreco(camisa.getPreco());
                    return ResponseEntity.ok(repository.save(cam));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}