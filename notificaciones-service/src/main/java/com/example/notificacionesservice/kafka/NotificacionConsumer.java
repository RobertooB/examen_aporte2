package com.example.notificacionesservice.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificacionConsumer {
    @KafkaListener(topics = "pedidos-topic", groupId = "notificaciones-group")
    public void consumirMensaje(String mensaje) {
        System.out.println("Pedido recibido correctamente: " + mensaje);
    }
    
}
