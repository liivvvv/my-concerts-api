package com.example.my_concerts_api.service;

import com.example.my_concerts_api.dto.ShowRequest;
import com.example.my_concerts_api.dto.ShowResponse;
import com.example.my_concerts_api.exception.ResourceNotFoundException;
import com.example.my_concerts_api.model.*;
import com.example.my_concerts_api.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShowService {
    private final ShowRepository showRepository;
    private final ArtistaRepository artistaRepository;
    private final LocalRepository localRepository;

    public ShowService(ShowRepository showRepository, ArtistaRepository artistaRepository, LocalRepository localRepository) {
        this.showRepository = showRepository;
        this.artistaRepository = artistaRepository;
        this.localRepository = localRepository;
    }

    public ShowResponse create(ShowRequest req) {
        Artista artista = artistaRepository.findById(req.getIdArtista())
                .orElseThrow(() -> new ResourceNotFoundException("Artista não encontrado: " + req.getIdArtista()));
        com.example.my_concerts_api.model.Local local = localRepository.findById(req.getIdLocal())
                .orElseThrow(() -> new ResourceNotFoundException("Local não encontrado: " + req.getIdLocal()));
        Show s = new Show();
        s.setTitulo(req.getTitulo());
        s.setData(req.getData());
        s.setDescricao(req.getDescricao());
        s.setStatus(req.getStatus());
        s.setArtista(artista);
        s.setLocal(local);
        s.setPrecoIngresso(req.getPrecoIngresso());
        s.setAvaliacao(req.getAvaliacao());
        s.setObservacoes(req.getObservacoes());
        Show saved = showRepository.save(s);
        return toResponse(saved);
    }

    public ShowResponse update(Long id, ShowRequest req) {
        Show s = showRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Show não encontrado: " + id));
        Artista artista = artistaRepository.findById(req.getIdArtista())
                .orElseThrow(() -> new ResourceNotFoundException("Artista não encontrado: " + req.getIdArtista()));
        com.example.my_concerts_api.model.Local local = localRepository.findById(req.getIdLocal())
                .orElseThrow(() -> new ResourceNotFoundException("Local não encontrado: " + req.getIdLocal()));
        s.setTitulo(req.getTitulo());
        s.setData(req.getData());
        s.setDescricao(req.getDescricao());
        s.setStatus(req.getStatus());
        s.setArtista(artista);
        s.setLocal(local);
        s.setPrecoIngresso(req.getPrecoIngresso());
        s.setAvaliacao(req.getAvaliacao());
        s.setObservacoes(req.getObservacoes());
        Show saved = showRepository.save(s);
        return toResponse(saved);
    }

    public ShowResponse findById(Long id) {
        Show s = showRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Show não encontrado: " + id));
        return toResponse(s);
    }

    public List<ShowResponse> findAll() {
        return showRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public void delete(Long id) {
        if (!showRepository.existsById(id)) throw new ResourceNotFoundException("Show não encontrado: " + id);
        showRepository.deleteById(id);
    }

    private ShowResponse toResponse(Show s) {
        ShowResponse r = new ShowResponse();
        r.setId(s.getId());
        r.setTitulo(s.getTitulo());
        r.setData(s.getData());
        r.setDescricao(s.getDescricao());
        r.setStatus(s.getStatus());
        r.setIdArtista(s.getArtista().getId());
        r.setIdLocal(s.getLocal().getId());
        r.setPrecoIngresso(s.getPrecoIngresso());
        r.setAvaliacao(s.getAvaliacao());
        r.setObservacoes(s.getObservacoes());
        return r;
    }
}
