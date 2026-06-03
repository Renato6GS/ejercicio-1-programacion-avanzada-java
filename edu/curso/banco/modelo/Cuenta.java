package edu.curso.banco.modelo;

import edu.curso.banco.contrato.Transaccionable;
import edu.curso.banco.estrategia.EstrategiaComision;

/**
 * Clase base abstracta del dominio.
 *
 * Pilares de POO que aplica:
 *  - Encapsulamiento: el saldo solo cambia mediante depositar()/retirar().
 *  - Abstracción: define el comportamiento común y deja retirar() y getTipo()
 *    como métodos abstractos para que cada subclase imponga sus propias reglas.
 *
 * Implementa Transaccionable, por lo que cualquier cuenta puede tratarse
 * de forma genérica a través de esa interfaz.
 */
public abstract class Cuenta implements Transaccionable {

    private final String numero;
    protected double saldo;                       // protected: visible para las subclases
    private final EstrategiaComision estrategiaComision; // Strategy inyectada

    protected Cuenta(String numero, double saldoInicial, EstrategiaComision estrategiaComision) {
        this.numero = numero;
        this.saldo = saldoInicial;
        this.estrategiaComision = estrategiaComision;
    }

    /** El depósito es igual para todas las cuentas, así que se define aquí. */
    @Override
    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a depositar debe ser positivo");
        }
        saldo += monto;
    }

    /** Cada tipo de cuenta decide cómo se retira -> polimorfismo. */
    @Override
    public abstract void retirar(double monto);

    /** Delegamos el cálculo de comisión a la estrategia (no hay if por tipo). */
    public double calcularComision(double monto) {
        return estrategiaComision.calcular(monto);
    }

    public String getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    /** Nombre legible del tipo de cuenta. */
    public abstract String getTipo();
}
