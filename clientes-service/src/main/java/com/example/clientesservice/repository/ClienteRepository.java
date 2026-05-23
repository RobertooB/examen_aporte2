package com.example.clientesservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.clientesservice.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
