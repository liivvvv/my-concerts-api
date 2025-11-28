package com.example.my_concerts_api.repository;

import com.example.my_concerts_api.model.FaixaSetlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FaixaSetlistRepository extends JpaRepository<FaixaSetlist, Long> {
    List<FaixaSetlist> findByShowIdOrderByOrdemFaixa(Long showId);
}
