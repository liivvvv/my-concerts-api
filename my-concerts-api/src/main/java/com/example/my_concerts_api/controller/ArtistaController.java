package com.example.my_concerts_api.controller;

import com.example.my_concerts_api.model.Artista;
import com.example.my_concerts_api.repository.ArtistaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/artistas")
public class ArtistaController {
    private final ArtistaRepository artistaRepository;
    public ArtistaController(ArtistaRepository artistaRepository) { this.artistaRepository = artistaRepository; }

    @GetMapping public List<Artista> list() { return artistaRepository.findAll(); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Artista create(@RequestBody Artista a) { return artistaRepository.save(a); }
}