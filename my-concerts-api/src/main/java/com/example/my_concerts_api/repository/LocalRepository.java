package com.example.my_concerts_api.repository;

import com.example.my_concerts_api.model.Local;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocalRepository extends JpaRepository<Local, Long> {
}
