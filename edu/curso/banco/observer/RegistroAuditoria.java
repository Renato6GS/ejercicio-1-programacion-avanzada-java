package edu.curso.banco.observer;

import edu.curso.banco.modelo.MovimientoDTO;

/** Observador que registra la operación para auditoría. */
public class RegistroAuditoria implements ObservadorTransaccion {
    @Override
    public void actualizar(MovimientoDTO m) {
        System.out.printf("AUDITORIA: %s | %s | Q%.2f%n",
                m.numeroCuenta(), m.tipoOperacion(), m.monto());
    }
}
