package edu.curso.banco.contrato;

/**
 * Contrato común: toda cuenta debe poder recibir depósitos y permitir retiros.
 * Gracias a esta interfaz, otras clases (como el servicio) pueden trabajar con
 * cualquier cuenta sin conocer su tipo concreto -> polimorfismo.
 */
public interface Transaccionable {
    void depositar(double monto);
    void retirar(double monto);
}
