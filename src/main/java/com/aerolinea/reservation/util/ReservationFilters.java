package com.aerolinea.reservation.util;

import com.aerolinea.reservation.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Clase utilitaria que centraliza las reglas de negocio expresadas como
 * funciones (Predicate/Consumer), para poder encadenarlas directamente
 * dentro del flujo reactivo (Flux) del controlador.
 *
 * No se instancia: todo el contenido se expone como constantes estáticas.
 */
public final class ReservationFilters {

    private ReservationFilters() {
        // Clase utilitaria: se evita la instanciación.
    }

    /**
     * Reserva "válida" para el negocio si:
     *  - el precio no es nulo y es mayor a 0, y
     *  - la lista de emails no es nula ni está vacía.
     */
    public static final Predicate<ReservationEvent> isValidReservation = event ->
            event.getPrice() != null
                    && event.getPrice() > 0
                    && event.getEmails() != null
                    && !event.getEmails().isEmpty();

    /**
     * Efecto secundario de "procesamiento": imprime por consola cada evento
     * que atraviesa el flujo (se usa con doOnNext, no modifica el evento).
     */
    public static final Consumer<ReservationEvent> printProcessedEvent = event ->
            System.out.println("Procesando reserva -> " + event);

}
