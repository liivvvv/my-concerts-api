package com.example.my_concerts_api.controller;

import com.example.my_concerts_api.model.Local;
import com.example.my_concerts_api.repository.LocalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/locais")
public class LocalController {
    private final LocalRepository localRepository;
    public LocalController(LocalRepository localRepository) { this.localRepository = localRepository; }

    @GetMapping public List<Local> list() { return localRepository.findAll(); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Local create(@RequestBody Local l) { return localRepository.save(l); }
}
