public class CuentaCorriente extends CuentaBancaria {
    double comisionPorTransaccion;
    double limiteSobreGiro;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double comisionPorTransaccion, double limiteSobreGiro) {
        super(numeroCuenta, titular, saldo);
        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSobreGiro = limiteSobreGiro;
    }

    @Override
    public String describir(){
        return super.describir() + " | Comisión por transacción: $" + comisionPorTransaccion;
    }

    @Override
    public double calcularComision() {
        return comisionPorTransaccion;
    }

    @Override
    public void realizarRetiro(double monto) {
        double posibleNuevoSaldo = getSaldo() - monto;

        if (posibleNuevoSaldo < limiteSobreGiro * (-1)) {
            System.out.println("El retiro no es posible");
        }else {
            posibleNuevoSaldo = posibleNuevoSaldo - comisionPorTransaccion;
            setSaldo(posibleNuevoSaldo);
        }


    }

}
