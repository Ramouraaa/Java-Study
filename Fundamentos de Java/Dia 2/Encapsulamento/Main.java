package Encapsulamento;
public class Main{
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.setNome("Caderno");
        produto.setPreco(15.50);
        produto.reporEstoque(100);

    }
}