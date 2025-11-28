package com.example.my_concerts_api.repository;

import com.example.my_concerts_api.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {
}
