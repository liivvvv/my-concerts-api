package com.example.my_concerts_api.controller;

import com.example.my_concerts_api.dto.ShowRequest;
import com.example.my_concerts_api.dto.ShowResponse;
import com.example.my_concerts_api.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/shows")
public class ShowController {
    private final ShowService showService;

    public ShowController(ShowService showService) { this.showService = showService; }

    @GetMapping
    public List<ShowResponse> list() { return showService.findAll(); }

    @GetMapping("/{id}")
    public ShowResponse get(@PathVariable Long id) { return showService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShowResponse create(@Valid @RequestBody ShowRequest req) { return showService.create(req); }

    @PutMapping("/{id}")
    public ShowResponse update(@PathVariable Long id, @Valid @RequestBody ShowRequest req) { return showService.update(id, req); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { showService.delete(id); }
}