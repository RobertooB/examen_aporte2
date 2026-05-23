package com.example.pedidosservice.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.pedidosservice.entity.Pedido;

@Service
public class PedidoEventPublisher {
    
     @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void publicarPedidoCreado(Pedido pedido) {
        String mensaje = String.format("Nuevo pedido: id=%d, clienteId=%d, productoId=%d, cantidad=%d",
                pedido.getId(), pedido.getClienteId(), pedido.getProductoId(), pedido.getCantidad());
        kafkaTemplate.send("pedidos-topic", mensaje);
    }
}
