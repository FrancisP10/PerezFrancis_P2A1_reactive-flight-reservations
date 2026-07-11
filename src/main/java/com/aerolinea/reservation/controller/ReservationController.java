package com.aerolinea.reservation.controller;

import com.aerolinea.reservation.model.ReservationEvent;
import com.aerolinea.reservation.util.ReservationFilters;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Controlador reactivo que expone el flujo de eventos de reserva.
 *
 * No hay conexión a base de datos: las reservas se generan en memoria con
 * Flux.just() y se procesan de forma no bloqueante mediante operadores
 * funcionales de Project Reactor.
 */
@RestController
public class ReservationController {

    @GetMapping(value = "/api/reservations/stream", produces = MediaType.APPLICATION_JSON_VALUE)
    public Flux<ReservationEvent> streamReservations() {

        // 5 reservas en memoria: 3 válidas y 2 inválidas (una por precio <= 0,
        // otra por lista de emails vacía).
        ReservationEvent valida1 = new ReservationEvent(
                "R-001", "Ana Torres", 250.0,
                List.of("ana.torres@example.com"));

        ReservationEvent invalidaPorPrecio = new ReservationEvent(
                "R-002", "Luis Paredes", 0.0,
                List.of("luis.paredes@example.com"));

        ReservationEvent valida2 = new ReservationEvent(
                "R-003", "Maria Gomez", 180.5,
                Arrays.asList("maria.gomez@example.com", "backup@example.com"));

        ReservationEvent invalidaPorEmails = new ReservationEvent(
                "R-004", "Carlos Ruiz", 320.0,
                Collections.emptyList());

        ReservationEvent valida3 = new ReservationEvent(
                "R-005", "Sofia Vega", 410.75,
                List.of("sofia.vega@example.com"));

        // Reserva genérica que se entrega SOLO si el flujo queda vacío tras el filtro.
        ReservationEvent reservaPorDefecto = new ReservationEvent(
                "R-000", "SIN RESERVAS VALIDAS", 0.0,
                Collections.emptyList());

        return Flux.just(valida1, invalidaPorPrecio, valida2, invalidaPorEmails, valida3)
                .filter(ReservationFilters.isValidReservation)
                .doOnNext(ReservationFilters.printProcessedEvent)
                .defaultIfEmpty(reservaPorDefecto);
    }
}
