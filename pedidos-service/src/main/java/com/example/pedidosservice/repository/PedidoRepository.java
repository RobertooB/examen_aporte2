package com.example.pedidosservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pedidosservice.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
