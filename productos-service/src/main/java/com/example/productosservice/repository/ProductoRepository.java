package com.example.productosservice.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productosservice.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}