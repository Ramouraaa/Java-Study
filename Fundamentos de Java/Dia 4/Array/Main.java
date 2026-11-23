package Array;
public class Main {
    public static void main(String[] args){
        Produto[] produtos = new Produto[5];
        produtos[0] = new Produto("Café", 6.50);
        produtos[1] = new Produto("Arroz", 4.90);
        produtos[2] = new Produto("Feijão", 6.90);
        produtos[3] = new Produto("Sabonete", 8.30);
        produtos[4] = new Produto("Tomate", 5.90);

        for(int i = 0; i < produtos.length; i++){
            System.out.println("Produto: " + produtos[i].nome);
            System.out.println("Preço: R$" + produtos[i].preco);
        }
    }
}