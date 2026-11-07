public class Main {
    public static void main(String[] args) {
        
        ContaBancaria conta = new ContaBancaria("Ramon", 12345, 6000);
        conta.depositar(4000);
        conta.consultarSaldo();
        conta.sacar(7000);
        conta.consultarSaldo();
    }
}