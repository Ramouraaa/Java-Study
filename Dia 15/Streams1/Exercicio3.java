package Streams1;
import java.util.HashMap;

public class Exercicio3 {
    HashMap<String, Double> produtos = new HashMap<>();

    public void adicionarProdutos(){
        produtos.put("Mouse", 17.40);
        produtos.put("Teclado", 20.15);
        produtos.put("Monitor", 210.99);
        produtos.put("Caixa de Som", 39.99);
        produtos.put("Headset", 49.99);
    }

    public void exibirPrecos(int limitePreco){
        produtos.entrySet()
            .stream()
            .filter(preco -> preco.getValue() < limitePreco)
            .forEach(preco -> System.out.println(preco.getValue() + "R$"));
    }
}
