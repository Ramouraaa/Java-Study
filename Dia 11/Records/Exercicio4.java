package Records;
public record Exercicio4(String titular, int agencia, int nmrConta, double saldo) {
    
    public void exibirSaldo(){
        System.out.println("Saldo: " + saldo + "R$");
    }
}
