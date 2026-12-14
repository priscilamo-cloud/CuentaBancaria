package Main;
import Banco.CuentaBancaria;
import Banco.Usuario;
import Externo.Ladron;

public class Main {
    public static void main(String[] args) {

        System.out.println("------------------------------------------------------------");
        System.out .println("              Simulador Bancario    ");
        System.out.println("------------------------------------------------------------");
        System.out.println("  Alumna: Priscila Patricia Martin Ortega");
        System.out.println("------------------------------------------------------------\n");

        // PASO 1: Crear un objeto Usuario y ejecutar usarCuenta()
        // El usuario legítimo crea la cuenta y realiza operaciones.
        // Desde el mismo paquete (banco), puede ver: public y protected.
        // No puede acceder a: private (saldo directo).

        Usuario usuario = new Usuario();
        CuentaBancaria cuentaGenerada = usuario.usarCuenta();

        /*
         * Desde clase Usuario (mismo paquete "banco"):
         *  - numeroCuenta (public)   ACCESIBLE
         *  - titular (protected)     ACCESIBLE (mismo paquete)
         *  - saldo (private)         No accesible directamente
         *  - getSaldo() (public)     ACCESIBLE  (metodo de acceso controlado)
         */

        // PASO 2: Crear un objeto Ladron y pasarle la cuenta generada.
        // El ladron, desde el paquete "externo", intenta acceder a la cuenta.

        Ladron ladron = new Ladron();
        CuentaBancaria cuentaTrasAtaque = ladron.robarDinero(cuentaGenerada);

        /*
         * RESULTADO ESPERADO desde clase Ladron (paquete externo):
         *  - numeroCuenta (public)    ACCESIBLE
         *  - titular (protected)      No accesible (paquete diferente, sin herencia)
         *  - saldo (private)          No accesible
         *  - No existe setSaldo()     No puede modificar el saldo arbitrariamente
         */

        // RESUMEN FINAL: estado de la cuenta despues del intento de robo

        System.out.println("--------------------------------------------------------");
        System.out.println("  RESUMEN FINAL  ");
        System.out.println("--------------------------------------------------------");

        // Solo accedemos mediante métodos públicos (interfaz controlada)
        System.out.println("Número de cuenta : " + cuentaTrasAtaque.numeroCuenta);
        System.out.println("Saldo final      : $" + cuentaTrasAtaque.getSaldo());

        /*
         * Observacion final:
         * El encapsulamiento garantizo que:
         *  1. El saldo solo pudo modificarse a través de depositar() y retirar().
         *  2. El titular no pudo ser leído ni modificado desde un paquete externo.
         *  3. El saldo nunca estuvo expuesto directamente; solo a través de getSaldo().
         *
         * Esto demuestra que un diseño correcto de clases con modificadores
         * de acceso protege la integridad de los datos en cualquier sistema.
         */

        System.out.println("\n[Main] Ejecución completada. Los datos de la cuenta permanecen íntegros.");
        System.out.println("-------------------------------------------------------------------------");
    }
}
