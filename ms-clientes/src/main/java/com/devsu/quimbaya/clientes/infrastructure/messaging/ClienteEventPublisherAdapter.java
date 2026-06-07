package com.devsu.quimbaya.clientes.infrastructure.messaging;

import com.devsu.quimbaya.clientes.application.port.out.ClienteEventPublisherPort;
import com.devsu.quimbaya.clientes.domain.model.Cliente;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * Adaptador de salida que publica los {@link ClienteEvent} en RabbitMQ,
 * implementando {@link ClienteEventPublisherPort}.
 *
 * <p>Traduce el dominio ({@code Cliente}) al evento de mensajería y lo envía al
 * exchange con la routing key correspondiente. Patrón Adapter.</p>
 */
@Component
@Slf4j
public class ClienteEventPublisherAdapter implements ClienteEventPublisherPort {

    private static final String RK_CREATED = "cliente.created";
    private static final String RK_UPDATED = "cliente.updated";
    private static final String RK_DELETED = "cliente.deleted";

    private final RabbitTemplate rabbitTemplate;
    private final String exchange;

    public ClienteEventPublisherAdapter(RabbitTemplate rabbitTemplate,
                                        @Value("${devsu.rabbitmq.exchange}") String exchange) {
        this.rabbitTemplate = rabbitTemplate;
        this.exchange = exchange;
    }

    @Override
    public void publicarCreado(Cliente cliente) {
        publicar("CREATED", RK_CREATED, cliente);
    }

    @Override
    public void publicarActualizado(Cliente cliente) {
        publicar("UPDATED", RK_UPDATED, cliente);
    }

    @Override
    public void publicarEliminado(String clienteId) {
        ClienteEvent event = new ClienteEvent(
                "DELETED", clienteId, null, null, null, Instant.now().toString());
        rabbitTemplate.convertAndSend(exchange, RK_DELETED, event);
        log.info("Publicado ClienteEvent DELETED clienteId={}", clienteId);
    }

    private void publicar(String tipo, String routingKey, Cliente c) {
        ClienteEvent event = new ClienteEvent(
                tipo, c.getClienteId(), c.getNombre(), c.getIdentificacion(),
                c.getEstado(), Instant.now().toString());
        rabbitTemplate.convertAndSend(exchange, routingKey, event);
        log.info("Publicado ClienteEvent {} clienteId={}", tipo, c.getClienteId());
    }
}
