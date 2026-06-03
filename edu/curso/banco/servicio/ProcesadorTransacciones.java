package edu.curso.banco.servicio;

import edu.curso.banco.modelo.Cuenta;
import edu.curso.banco.modelo.MovimientoDTO;
import edu.curso.banco.observer.ObservadorTransaccion;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio que coordina las operaciones y actúa como SUJETO del patrón Observer:
 * mantiene una lista de observadores y les avisa cada vez que ocurre un movimiento.
 *
 * Responsabilidad única (SOLID-S): orquestar la transacción y notificar.
 * Trabaja con Cuenta de forma polimórfica, sin conocer el tipo concreto.
 */
public class ProcesadorTransacciones {

    private final List<ObservadorTransaccion> observadores = new ArrayList<>();

    public void agregarObservador(ObservadorTransaccion observador) {
        observadores.add(observador);
    }

    public void procesarDeposito(Cuenta cuenta, double monto) {
        cuenta.depositar(monto);
        notificar(new MovimientoDTO(cuenta.getNumero(), "DEPOSITO", monto));
    }

    public void procesarRetiro(Cuenta cuenta, double monto) {
        cuenta.retirar(monto);
        notificar(new MovimientoDTO(cuenta.getNumero(), "RETIRO", monto));
    }

    private void notificar(MovimientoDTO movimiento) {
        for (ObservadorTransaccion observador : observadores) {
            observador.actualizar(movimiento);
        }
    }
}
