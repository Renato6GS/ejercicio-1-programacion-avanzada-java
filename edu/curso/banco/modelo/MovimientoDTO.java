package edu.curso.banco.modelo;

/**
 * Objeto de valor inmutable (record) que representa un movimiento realizado.
 * Java genera automáticamente el constructor, los accesores, toString(),
 * equals() y hashCode(). Ideal para transportar datos sin lógica interna.
 */
public record MovimientoDTO(String numeroCuenta, String tipoOperacion, double monto) {
}
