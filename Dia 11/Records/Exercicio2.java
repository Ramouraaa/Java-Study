package Records;
public record Exercicio2(String nome, double preco, int quantidade) {
    
    public double calcularValorTotal(){
        return preco * quantidade;
    }

    //Teste no Main
    /*
        Exercicio2 produto = new Exercicio2("Lapís", 2.50, 230);

        System.out.println("Valor: " + produto.calcularValorTotal() + "R$"); */
}
