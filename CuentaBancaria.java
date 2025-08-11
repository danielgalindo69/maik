public class CuentaBancaria {
     String titular;
     String numeroCuenta;
    double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }


    public void mostrarDatos() { 
        System.out.println("Titular: " + titular);
        System.out.println("Número de Cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser mayor que cero.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida.");
        }
    }

    public void transferir(CuentaBancaria destino, double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            this.retirar(cantidad);
            destino.depositar(cantidad);
            System.out.println("Transferencia exitosa " + cantidad   );
        } else {
            System.out.println("Transferencia fallida. Verifica el saldo y la cantidad.");
        }
    }


    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Juan Pérez", "12345", 1000);
        CuentaBancaria cuenta2 = new CuentaBancaria("Ana López", "67890", 500);

        cuenta1.mostrarDatos();
        cuenta2.mostrarDatos();

        cuenta1.transferir(cuenta2, 200);
        cuenta1.mostrarDatos();
        cuenta2.mostrarDatos();
    }
}


