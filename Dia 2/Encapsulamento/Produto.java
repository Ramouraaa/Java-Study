package Encapsulamento;
public class Produto {
    private String nome;
    private double preco;
    private int estoque;

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        if (preco >= 0)
            this.preco = preco;
        else
            System.out.println("Preço inválido!");
    }

    public void retirarEstoque(int quantidade) {
        if (quantidade <= estoque)
            estoque -= quantidade;
        else
            System.out.println("Quantidade indisponivel em estoque");
    }

    public void reporEstoque(int quantidade) {
        if (quantidade > 0)
            estoque += quantidade;
        else
            System.out.println("Quantidade inválida!");
    }
}
