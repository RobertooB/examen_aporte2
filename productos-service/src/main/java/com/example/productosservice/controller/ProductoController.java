package com.example.productosservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.productosservice.entity.Producto;
import com.example.productosservice.repository.ProductoRepository;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    
     @Autowired
    private ProductoRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@RequestBody Producto producto) {
        return repository.save(producto);
    }

    @GetMapping
    public List<Producto> listar() {
        return repository.findAll();
    }

    @PutMapping("/{id}/restar-stock")
    public Producto restarStock(@PathVariable Long id, @RequestParam Integer cantidad) {
        Producto producto = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
        if (producto.getStock() < cantidad) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stock insuficiente");
        }
        producto.setStock(producto.getStock() - cantidad);
        return repository.save(producto);
    }
}
