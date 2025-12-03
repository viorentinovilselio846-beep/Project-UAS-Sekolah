package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demospringboot.entity.Guru;

public interface GuruRepository extends JpaRepository<Guru, Long> {}
