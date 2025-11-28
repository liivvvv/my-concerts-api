package com.example.my_concerts_api.repository;

import com.example.my_concerts_api.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeneroRepository extends JpaRepository<Genero, Long> {
}
