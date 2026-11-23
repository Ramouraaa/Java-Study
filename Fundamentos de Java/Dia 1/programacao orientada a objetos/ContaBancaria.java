public class ContaBancaria {
    String nome_do_titular;
    int numero_da_conta;
    int saldo;

    public ContaBancaria(String nome_do_titular, int numero_da_conta, int saldo) {
        this.nome_do_titular = nome_do_titular;
        this.numero_da_conta = numero_da_conta;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {
        if(valor <= saldo) {
            saldo -= valor;
        }
        else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }

    public void consultarSaldo() {
        System.out.println("Saldo atual: " + saldo);
    }
}
