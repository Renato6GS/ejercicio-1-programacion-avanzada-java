package edu.curso.banco.modelo;

import edu.curso.banco.estrategia.EstrategiaComision;

/**
 * Cuenta corriente.
 * Regla: permite sobregiro hasta un límite definido.
 */
public class CuentaCorriente extends Cuenta {

    private final double limiteSobregiro;

    public CuentaCorriente(String numero, double saldoInicial,
                           double limiteSobregiro, EstrategiaComision estrategiaComision) {
        super(numero, saldoInicial, estrategiaComision);
        this.limiteSobregiro = limiteSobregiro;
    }

    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser positivo");
        }
        if (monto > saldo + limiteSobregiro) {
            throw new IllegalArgumentException("Límite de sobregiro excedido");
        }
        saldo -= monto; // el saldo puede quedar negativo dentro del límite
    }

    @Override
    public String getTipo() {
        return "Cuenta corriente";
    }
}
