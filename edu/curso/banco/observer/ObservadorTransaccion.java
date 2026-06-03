package edu.curso.banco.observer;

import edu.curso.banco.modelo.MovimientoDTO;

/**
 * Patrón Observer.
 * Cualquier interesado en enterarse de una transacción implementa esto.
 */
public interface ObservadorTransaccion {
    void actualizar(MovimientoDTO movimiento);
}
