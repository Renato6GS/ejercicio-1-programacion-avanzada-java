package edu.curso.banco.estrategia;

/** Comisión para cuentas corrientes: 2% del monto. */
public class ComisionCorriente implements EstrategiaComision {
    @Override
    public double calcular(double monto) {
        return monto * 0.02;
    }
}
