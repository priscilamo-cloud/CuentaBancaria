package Externo;

import Banco.CuentaBancaria;
public class Ladron {
    /**
     * Intenta acceder y modificar los atributos de la cuenta bancaria
     * desde un paquete externo.
     *
     * @param cuenta objeto CuentaBancaria recibido
     * @return el mismo objeto CuentaBancaria (sin cambios en atributos protegidos)
     */
    public CuentaBancaria robarDinero(CuentaBancaria cuenta) {

        System.out.println("----------------------------------------");
        System.out.println("  CLASE LADRON (paquete: externo)");
        System.out.println("----------------------------------------");
        System.out.println("\n--- Intentos de acceso a atributos de CuentaBancaria ---\n");

        // ACCESO PERMITIDO: numeroCuenta es public
        // Cualquier clase desde cualquier paquete puede leer este atributo.

        System.out.println("Numero de cuenta (public):  " + cuenta.numeroCuenta);
        System.out.println("[OK] 'numeroCuenta' es public, accesible desde paquete externo.");

        // ACCESO NO PERMITIDO: titular es protected
        // Los atributos protected son visibles en el mismo paquete o en
        // subclases, pero NO desde clases externas sin relación de herencia.
        //
        // Si se descomenta la siguiente línea, el compilador lanzara:
        //   error: titular has protected access in CuentaBancaria
        //
        //   System.out.println(cuenta.titular);
        System.out.println("[BLOQUEADO] 'titular' es protected, NO accesible desde paquete externo.");
        System.out.println("  >> Error de compilacion si se intenta: cuenta.titular");

        // ACCESO NO PERMITIDO: saldo es private
        // Los atributos private son completamente invisibles fuera de la
        // clase que los declara, sin importar el paquete.
        //
        // Si se descomenta la siguiente linea, el compilador lanzara:
        //   error: saldo has private access in CuentaBancaria
        //
        //   System.out.println(cuenta.saldo);
        System.out.println("[BLOQUEADO] 'saldo' es private, NO accesible desde ningun paquete externo.");
        System.out.println("  >> Error de compilacion si se intenta: cuenta.saldo");

        // INTENTO DE MODIFICACIÓN DIRECTA DE ATRIBUTOS BLOQUEADOS
        //
        // Las siguientes instrucciones tambien generarian error de compilacion:
        //
        //   cuenta.titular = "Ladron Anonimo";   // protected ERROR
        //   cuenta.saldo   = 0.0;                 // private  ERROR
        //
        // No existe tampoco un metodo setSaldo() en CuentaBancaria,
        // por lo que el Ladron no tiene ninguna via directa para alterar el saldo.

        System.out.println("[BLOQUEADO] Modificar 'titular' directamente, ERROR de compilacion.");
        System.out.println("[BLOQUEADO] Modificar 'saldo' directamente, ERROR de compilacion.");

        // ACCESO PERMITIDO a metodos public de CuentaBancaria
        // Aunque son publicos, el Ladron solo puede usar los metodos
        // que existen. No hay setSaldo(), así que no puede asignar un
        // valor al saldo.
        // Se puede intentar retirar, pero la logica valida fondos.

        System.out.println("\n--- Intento de retirar usando metodo publico ---");
        try {
            cuenta.retirar(-500.00); // Monto invalido: la validacion lo rechazara
        } catch (Exception e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        }

        System.out.println("\n[Ladron] No pudo acceder ni modificar los datos protegidos. ¡Encapsulamiento exitoso!\n");

        return cuenta;
    }
}
