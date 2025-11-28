package com.example.my_concerts_api.repository;

import com.example.my_concerts_api.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowRepository extends JpaRepository<Show, Long> {
}
