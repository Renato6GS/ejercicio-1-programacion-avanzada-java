package edu.curso.banco.estrategia;

/**
 * Patrón Strategy.
 * Define UNA sola capacidad: calcular la comisión sobre un monto.
 * Cada tipo de cuenta puede recibir una estrategia distinta sin tocar
 * el código de la cuenta (principio Abierto/Cerrado de SOLID).
 */
public interface EstrategiaComision {
    double calcular(double monto);
}
