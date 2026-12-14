package Banco;

public class Usuario {
    /**
     * Crea una cuenta bancaria, realiza operaciones legitimas
     * y demuestra qué atributos son accesibles desde el mismo paquete.
     *
     * @return el objeto CuentaBancaria creado
     */
    public CuentaBancaria usarCuenta() {

        System.out.println("----------------------------------------");
        System.out.println("  CLASE USUARIO (paquete: banco)");
        System.out.println("----------------------------------------");

        // Creamos una cuenta bancaria con saldo inicial
        CuentaBancaria cuenta = new CuentaBancaria("001-123456", "Priscila Patricia Martin Ortega", 5000.00);

        System.out.println("\n--- Operaciones legítimas sobre la cuenta ---");

        // Operaciones legitimas mediante metodos publicos
        cuenta.depositar(1500.00);
        cuenta.retirar(200.00);

        // Intento de retiro con fondos insuficientes (prueba de validacion)
        cuenta.retirar(99999.00);

        System.out.println("\n--- Acceso a atributos desde el mismo paquete (banco) ---");

        // ACCESO PERMITIDO: numeroCuenta es public, visible desde cualquier lugar
        System.out.println("Número de cuenta (public):   " + cuenta.numeroCuenta);

        // ACCESO PERMITIDO: titular es protected, visible dentro del mismo paquete
        System.out.println("Titular de la cuenta (protected): " + cuenta.titular);

        // ACCESO PERMITIDO: getSaldo() es un metodo public acceso controlado al saldo
        System.out.println("Saldo actual (via getSaldo): $" + cuenta.getSaldo());

        /*
         * ACCESO NO PERMITIDO ( se le comenta):
         *
         *   double saldoDirecto = cuenta.saldo;
         *
         * Si se descomenta la linea anterior, el compilador arrojara el siguiente error:
         *   error: saldo has private access in CuentaBancaria
         *
         * Esto se debe a que 'saldo' es private: ni siquiera dentro del mismo paquete
         * pueden acceder otras clases directamente a un atributo privado.
         * Solo la propia clase CuentaBancaria puede leer/modificar 'saldo' internamente.
         */
        System.out.println("\n[Usuario] Acceso directo a 'saldo' (private), NO PERMITIDO (ver comentario en codigo)");

        System.out.println("\n[Usuario] Operaciones completadas correctamente.\n");

        // Retornamos la cuenta para que pueda ser usada por otras clases
        return cuenta;
    }
}
