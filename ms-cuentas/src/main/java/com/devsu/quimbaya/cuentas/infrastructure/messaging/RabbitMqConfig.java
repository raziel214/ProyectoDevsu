package com.devsu.quimbaya.cuentas.infrastructure.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.ExchangeBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper;
import org.springframework.amqp.support.converter.Jackson2JavaTypeMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Topología de RabbitMQ del lado consumidor (ms-cuentas).
 *
 * <p>Declara (idempotente) el exchange de clientes, la cola de sincronización
 * con su Dead Letter Queue, el binding por routing key, y el converter JSON.</p>
 *
 * <p>El converter usa precedencia <b>INFERRED</b>: deserializa al tipo del
 * parámetro del listener ({@code ClienteEvent} local), ignorando el header
 * {@code __TypeId__} del productor (que apunta a una clase de ms-clientes).</p>
 */
@Configuration
public class RabbitMqConfig {

    @Value("${devsu.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${devsu.rabbitmq.cliente-sync-queue}")
    private String queueName;

    @Value("${devsu.rabbitmq.cliente-sync-dlq}")
    private String dlqName;

    @Value("${devsu.rabbitmq.cliente-routing-key}")
    private String routingKey;

    @Bean
    public TopicExchange clientesExchange() {
        return ExchangeBuilder.topicExchange(exchangeName).durable(true).build();
    }

    @Bean
    public Queue clienteSyncDlq() {
        return QueueBuilder.durable(dlqName).build();
    }

    @Bean
    public Queue clienteSyncQueue() {
        return QueueBuilder.durable(queueName)
                // Los mensajes fallidos (tras reintentos) van a la DLQ.
                .withArgument("x-dead-letter-exchange", "")
                .withArgument("x-dead-letter-routing-key", dlqName)
                .build();
    }

    @Bean
    public Binding clienteSyncBinding() {
        return BindingBuilder.bind(clienteSyncQueue()).to(clientesExchange()).with(routingKey);
    }

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter();
        DefaultJackson2JavaTypeMapper typeMapper = new DefaultJackson2JavaTypeMapper();
        typeMapper.setTypePrecedence(Jackson2JavaTypeMapper.TypePrecedence.INFERRED);
        converter.setJavaTypeMapper(typeMapper);
        return converter;
    }
}
