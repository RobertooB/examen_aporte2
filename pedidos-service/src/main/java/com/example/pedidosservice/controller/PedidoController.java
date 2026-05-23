package com.example.pedidosservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.pedidosservice.entity.Pedido;
import com.example.pedidosservice.kafka.PedidoEventPublisher;
import com.example.pedidosservice.repository.PedidoRepository;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    
     @Autowired
    private PedidoRepository repository;

    @Autowired
    private PedidoEventPublisher publisher;

    @Autowired
    private RestTemplate restTemplate;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pedido crear(@RequestBody Pedido pedido) {
        // Restar stock en productos-service antes de registrar el pedido
        String url = "http://productos-service/productos/" + pedido.getProductoId() + "/restar-stock?cantidad=" + pedido.getCantidad();
        try {
            restTemplate.put(url, null);
        } catch (HttpClientErrorException e) {
            throw new ResponseStatusException(e.getStatusCode(), "Error en productos-service: " + e.getResponseBodyAsString());
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error de red/comunicación al restar stock: " + e.getMessage());
        }

        Pedido guardado = repository.save(pedido);
        publisher.publicarPedidoCreado(guardado);
        return guardado;
    }

    @GetMapping
    public List<Pedido> listar() {
        return repository.findAll();
    }
}
