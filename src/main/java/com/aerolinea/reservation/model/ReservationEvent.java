package com.aerolinea.reservation.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Evento de reserva 100% inmutable.
 *
 * Reglas de inmutabilidad aplicadas:
 *  - Clase declarada como {@code final}: no puede extenderse para alterar su comportamiento.
 *  - Todos los atributos son {@code final}: se asignan una única vez, en el constructor.
 *  - No existen setters: el estado no puede modificarse después de crear el objeto.
 *  - Copia defensiva en el constructor: se construye una nueva lista a partir de la
 *    recibida por parámetro, de modo que si el llamador modifica la lista original
 *    después de crear el evento, el estado interno de este objeto no se ve afectado.
 *  - Copia defensiva en el getter: se retorna una nueva lista en cada llamada, de modo
 *    que quien reciba el resultado no pueda mutar la colección interna del objeto.
 */
public final class ReservationEvent {

    private final String id;
    private final String passengerName;
    private final Double price;
    private final List<String> emails;

    public ReservationEvent(String id, String passengerName, Double price, List<String> emails) {
        this.id = id;
        this.passengerName = passengerName;
        this.price = price;
        this.emails = (emails == null) ? new ArrayList<>() : new ArrayList<>(emails);
    }

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public Double getPrice() {
        return price;
    }

    public List<String> getEmails() {
        // Copia defensiva: se devuelve una copia nueva, nunca la referencia interna.
        return new ArrayList<>(emails);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ReservationEvent)) return false;
        ReservationEvent that = (ReservationEvent) o;
        return Objects.equals(id, that.id)
                && Objects.equals(passengerName, that.passengerName)
                && Objects.equals(price, that.price)
                && Objects.equals(emails, that.emails);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, passengerName, price, emails);
    }

    @Override
    public String toString() {
        return "ReservationEvent{" +
                "id='" + id + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", price=" + price +
                ", emails=" + emails +
                '}';
    }
}
