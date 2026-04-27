public class CuentaAhorros extends CuentaBancaria {
    double tasaInteresMensual;
    double saldoMinimo;

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteresMensual, double saldoMinimo) {
        super(numeroCuenta, titular, saldo);
        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }

    @Override
    public String describir(){
        return super.describir() + " | Tasa mensual: " + tasaInteresMensual + " %";
    }

    @Override
    public double calcularComision(){
        if (getSaldo() >= saldoMinimo){
            return 0.0;
        }else {
            return 12000.0;
        }
    }

    public void realizarRetiro(double monto, boolean esUrgente) {
        double nuevoSaldo = getSaldo() - monto;
        setSaldo(nuevoSaldo);

        if (esUrgente && nuevoSaldo < saldoMinimo) {
            nuevoSaldo = nuevoSaldo - calcularComision();
        }

        setSaldo(nuevoSaldo);
    }

    public double calcularInteresDelMes() {
        return getSaldo() * tasaInteresMensual / 100;
    }
}
