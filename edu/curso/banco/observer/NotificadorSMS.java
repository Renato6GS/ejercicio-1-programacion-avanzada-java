package edu.curso.banco.observer;

import edu.curso.banco.modelo.MovimientoDTO;

/** Observador que "envía" un SMS al cliente. */
public class NotificadorSMS implements ObservadorTransaccion {
    @Override
    public void actualizar(MovimientoDTO m) {
        System.out.printf("SMS: %s de Q%.2f en cuenta %s%n",
                m.tipoOperacion(), m.monto(), m.numeroCuenta());
    }
}
