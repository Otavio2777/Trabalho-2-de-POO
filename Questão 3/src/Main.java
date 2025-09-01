public class Main {
    public static void main(String[] args) throws Exception {
        ContaBancaria conta = new ContaBancaria(419, 2000);
        System.out.println("Numero da conta: "+conta.getNumerodaconta()+" Saldo: "+" "+ conta.getSaldo());
        conta.Depositar(500);
        System.out.println("Numero da conta: "+conta.getNumerodaconta()+" Depositar:500 "+" Saldo: "+" "+ conta.getSaldo());
        conta.Sacar(200);
        System.out.println("Numero da conta: "+conta.getNumerodaconta()+" Sacar:200 "+" Sacar: "+" Saldo: "+" "+ conta.getSaldo());

    }
}
