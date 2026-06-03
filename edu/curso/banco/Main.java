package edu.curso.banco;

import edu.curso.banco.fabrica.CuentaFactory;
import edu.curso.banco.modelo.Cuenta;
import edu.curso.banco.observer.NotificadorSMS;
import edu.curso.banco.observer.RegistroAuditoria;
import edu.curso.banco.servicio.ProcesadorTransacciones;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Inicialización de servicio y observadores
        ProcesadorTransacciones procesador = new ProcesadorTransacciones();
        procesador.agregarObservador(new NotificadorSMS());
        procesador.agregarObservador(new RegistroAuditoria());

        // Creación de cuentas
        List<Cuenta> cuentas = List.of(
                CuentaFactory.crearCuenta("AHORRO",    "AHO-001", 1000.0),
                CuentaFactory.crearCuenta("CORRIENTE", "COR-001",  500.0),
                CuentaFactory.crearCuenta("INVERSION", "INV-001", 5000.0)
        );

        // Generación de depósitos
        System.out.println("=== Depositos ===");
        for (Cuenta cuenta : cuentas) {
            procesador.procesarDeposito(cuenta, 300.0);
        }

        // Retiros con reglas distintas por tipo de cuenta
        System.out.println("\n=== Retiros ===");
        procesador.procesarRetiro(cuentas.get(0), 200.0);  // ahorro: dentro del saldo
        procesador.procesarRetiro(cuentas.get(1), 900.0);  // corriente: usa sobregiro
        procesador.procesarRetiro(cuentas.get(2), 1000.0); // inversion: respeta el mínimo

        // Intento que viola una regla (se captura la excepción)
        System.out.println("\n=== Operacion invalida ===");
        try {
            procesador.procesarRetiro(cuentas.get(0), 999999.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        // Estado final más la suma de comisiones
        System.out.println("\n=== Estado final ===");
        for (Cuenta cuenta : cuentas) {
            double comision = cuenta.calcularComision(100.0);
            System.out.printf("%s | %-18s | Saldo: Q%8.2f | Comisión sobre Q100: Q%.2f%n",
                    cuenta.getNumero(), cuenta.getTipo(), cuenta.getSaldo(), comision);
        }
    }
}
