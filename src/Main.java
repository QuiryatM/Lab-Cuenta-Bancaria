//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CuentaBancaria cuentaUno = new CuentaAhorros("12345" , "Pepito" , 50000, 10, 30000);
        CuentaBancaria cuentaDos = new CuentaCorriente("54321","Pepa" , 100000 , 20 , 100000);
        CuentaBancaria cuentaTres = new CuentaInversion("56789", "Grank" , 150_000 , 15, 24, 10000 );

        System.out.println(cuentaUno.describir());
        System.out.println(cuentaDos.describir());
        System.out.println(cuentaTres.describir());
        System.out.println("===================================");

        System.out.println("Comisión: $" + cuentaUno.calcularComision());
        System.out.println("Comisión: $" + cuentaDos.calcularComision());
        System.out.println("Comisión: $" + cuentaTres.calcularComision());
        System.out.println("===================================");

        cuentaUno.realizarRetiro(500000.0);
        cuentaDos.realizarRetiro(500000.0);
        cuentaTres.realizarRetiro(500000.0);

        System.out.println("Saldo resultante: $" + (cuentaUno.getSaldo()));
        System.out.println("Saldo resultante: $" + (cuentaDos.getSaldo()));
        System.out.println("Saldo resultante: $" + (cuentaTres.getSaldo()));
        System.out.println("===================================");


        //¿por qué fue necesario usar CuentaBancaria como tipo de variable en lugar de cada tipo específico?
        //Fue necesario usar CuentaBancaria porque así puedo usar el mismo tipo de variable para diferentes tipos de cuentas.

        //¿Qué ventaja concreta te dio eso?
        //No repetir ni cambiar el código.


    }

}