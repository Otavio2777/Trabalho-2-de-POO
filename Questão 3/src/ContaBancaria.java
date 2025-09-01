public class ContaBancaria {
    private int Numerodaconta;
    private double Saldo;

    public ContaBancaria(int Numerodaconta, double saldo) {
        this.Numerodaconta = Numerodaconta;
        this.Saldo = saldo;
    }

    public void Depositar(double valor) {
        this.Saldo += valor;
    }

    public void Sacar(double valor) {
        this.Saldo -= valor;
    }

    public double getSaldo() {
        return Saldo;
    }

    public int getNumerodaconta() {
        return Numerodaconta;
    }
    

}
