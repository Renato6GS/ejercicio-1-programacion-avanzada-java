package edu.curso.banco.estrategia;

/** Comisión para cuentas de ahorro: 1% del monto. */
public class ComisionAhorro implements EstrategiaComision {
    @Override
    public double calcular(double monto) {
        return monto * 0.01;
    }
}
