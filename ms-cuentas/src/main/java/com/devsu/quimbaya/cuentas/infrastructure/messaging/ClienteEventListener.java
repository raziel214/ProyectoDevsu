package com.devsu.quimbaya.cuentas.infrastructure.messaging;

import com.devsu.quimbaya.cuentas.application.port.in.SincronizarClienteUseCase;
import com.devsu.quimbaya.cuentas.domain.model.ClienteRef;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * Adaptador de entrada de mensajería: consume los {@link ClienteEvent} de
 * RabbitMQ y actualiza la réplica local mediante el caso de uso de
 * sincronización.
 *
 * <p>Traduce el evento (DTO de infraestructura) al dominio ({@code ClienteRef})
 * para que la aplicación no conozca RabbitMQ. Patrón Adapter.</p>
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class ClienteEventListener {

    private static final String EVENT_DELETED = "DELETED";

    private final SincronizarClienteUseCase sincronizarClienteUseCase;

    @RabbitListener(queues = "${devsu.rabbitmq.cliente-sync-queue}")
    public void onClienteEvent(ClienteEvent event) {
        log.info("ClienteEvent recibido: {} clienteId={}", event.eventType(), event.clienteId());

        if (EVENT_DELETED.equalsIgnoreCase(event.eventType())) {
            sincronizarClienteUseCase.eliminar(event.clienteId());
            return;
        }

        ClienteRef ref = ClienteRef.builder()
                .clienteId(event.clienteId())
                .nombre(event.nombre())
                .identificacion(event.identificacion())
                .estado(event.estado())
                .build();
        sincronizarClienteUseCase.sincronizar(ref);
    }
}
