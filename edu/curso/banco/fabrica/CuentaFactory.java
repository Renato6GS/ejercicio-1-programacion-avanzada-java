package edu.curso.banco.fabrica;

import edu.curso.banco.estrategia.ComisionAhorro;
import edu.curso.banco.estrategia.ComisionCorriente;
import edu.curso.banco.estrategia.ComisionInversion;
import edu.curso.banco.modelo.Cuenta;
import edu.curso.banco.modelo.CuentaAhorro;
import edu.curso.banco.modelo.CuentaCorriente;
import edu.curso.banco.modelo.CuentaInversion;

/**
 * Patrón Factory.
 * Centraliza la creación de cuentas. Quien la usa solo dice "quiero AHORRO"
 * y no necesita conocer el constructor concreto ni qué estrategia de comisión
 * lleva cada tipo.
 */
public class CuentaFactory {

    public static Cuenta crearCuenta(String tipo, String numero, double saldoInicial) {
        return switch (tipo.toUpperCase()) {
            case "AHORRO"    -> new CuentaAhorro(numero, saldoInicial, new ComisionAhorro());
            case "CORRIENTE" -> new CuentaCorriente(numero, saldoInicial, 500.0, new ComisionCorriente());
            case "INVERSION" -> new CuentaInversion(numero, saldoInicial, 1000.0, new ComisionInversion());
            default -> throw new IllegalArgumentException("Tipo de cuenta no soportado: " + tipo);
        };
    }
}
