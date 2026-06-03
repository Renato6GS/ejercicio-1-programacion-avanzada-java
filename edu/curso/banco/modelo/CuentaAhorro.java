package edu.curso.banco.modelo;

import edu.curso.banco.estrategia.EstrategiaComision;

/**
 * Cuenta de ahorro.
 * Regla: NO se puede retirar más del saldo disponible.
 */
public class CuentaAhorro extends Cuenta {

    public CuentaAhorro(String numero, double saldoInicial, EstrategiaComision estrategiaComision) {
        super(numero, saldoInicial, estrategiaComision);
    }

    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser positivo");
        }
        if (monto > saldo) {
            throw new IllegalArgumentException("Fondos insuficientes en cuenta de ahorro");
        }
        saldo -= monto;
    }

    @Override
    public String getTipo() {
        return "Cuenta de ahorro";
    }
}
