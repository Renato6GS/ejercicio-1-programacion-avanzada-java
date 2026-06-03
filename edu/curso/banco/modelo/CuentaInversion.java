package edu.curso.banco.modelo;

import edu.curso.banco.estrategia.EstrategiaComision;

/**
 * Cuenta de inversión.
 * Regla: solo permite retirar si el saldo restante no baja de un mínimo.
 */
public class CuentaInversion extends Cuenta {

    private final double saldoMinimo;

    public CuentaInversion(String numero, double saldoInicial,
                           double saldoMinimo, EstrategiaComision estrategiaComision) {
        super(numero, saldoInicial, estrategiaComision);
        this.saldoMinimo = saldoMinimo;
    }

    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser positivo");
        }
        if (saldo - monto < saldoMinimo) {
            throw new IllegalArgumentException(
                "El retiro dejaría el saldo por debajo del mínimo de inversión (Q" + saldoMinimo + ")");
        }
        saldo -= monto;
    }

    @Override
    public String getTipo() {
        return "Cuenta de inversión";
    }
}
