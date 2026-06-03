package edu.curso.banco.estrategia;

/** Comisión para cuentas de inversión: 1.5% del monto. */
public class ComisionInversion implements EstrategiaComision {
    @Override
    public double calcular(double monto) {
        return monto * 0.015;
    }
}
