package com.example.prueba_sena.controller;

import com.example.prueba_sena.model.Libreta;
import com.example.prueba_sena.repository.LibretaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libreta")
public class LibretaController{

    private final LibretaRepository repo;

    public LibretaController(LibretaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Libreta> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Libreta agregar(@RequestBody Libreta est) {
        return repo.save(est);
    }

    @GetMapping("/{id}")
    public Libreta obtener(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repo.deleteById(id);
    }
}



