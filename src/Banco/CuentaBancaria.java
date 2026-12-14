package Banco;

public class CuentaBancaria {
    // public: accesible desde cualquier clase y paquete sin restriccion
    public String numeroCuenta;

    // protected: accesible dentro del mismo paquete y desde subclases en otros paquetes
    protected String titular;

    // private: Solo accesible dentro de esta misma clase
    private double saldo;

    /**
     * Constructor de la cuenta bancaria.
     *
     * @param numeroCuenta Número identificador de la cuenta
     * @param titular      Nombre del titular de la cuenta
     * @param saldoInicial Saldo inicial de la cuenta
     */
    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        // El saldo se asigna internamente; no existe setter público para protegerlo
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
            System.out.println("Advertencia: el saldo inicial no puede ser negativo. Se establece en 0.");
        }
    }

    /**
     * Deposita una cantidad positiva en la cuenta.
     * Controla que el monto sea válido antes de modificar el saldo.
     *
     * @param cantidad Monto a depositar
     */
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso de $" + cantidad + ". Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Error: la cantidad a depositar debe ser mayor a cero.");
        }
    }

    /**
     * Retira una cantidad de la cuenta si hay fondos suficientes.
     * Protege el saldo contra retiros inválidos o sin fondos.
     *
     * @param cantidad Monto a retirar
     */
    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: la cantidad a retirar debe ser mayor a cero.");
        } else if (cantidad > saldo) {
            System.out.println("Error: fondos insuficientes. Saldo actual: $" + saldo);
        } else {
            saldo -= cantidad;
            System.out.println("Retiro exitoso de $" + cantidad + ". Nuevo saldo: $" + saldo);
        }
    }

    /**
     * Devuelve el saldo actual de la cuenta.
     * Es el único medio controlado para consultar el atributo private saldo.
     *
     * @return saldo actual
     */
    public double getSaldo() {
        return saldo;
    }

    /*
     * El saldo únicamente debe modificarse a través de depositar() y retirar(),
     * garantizando que las operaciones sean validadas y controladas.
     */
}
