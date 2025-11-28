package com.example.my_concerts_api.controller;

import com.example.my_concerts_api.model.Genero;
import com.example.my_concerts_api.repository.GeneroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/generos")
public class GeneroController {
    private final GeneroRepository generoRepository;
    public GeneroController(GeneroRepository generoRepository) { this.generoRepository = generoRepository; }

    @GetMapping public List<Genero> list() { return generoRepository.findAll(); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Genero create(@RequestBody Genero g) { return generoRepository.save(g); }
}
