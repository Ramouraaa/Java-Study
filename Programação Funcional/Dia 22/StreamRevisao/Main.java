package StreamRevisao;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){
        
        List<Exercicio4> produtos = new ArrayList<>(Arrays.asList(
            new Exercicio4("Notebook", 3500),
            new Exercicio4("Mouse", 80),
            new Exercicio4("Teclado", 150),
            new Exercicio4("Monitor", 1200),
            new Exercicio4("Headset", 500),
            new Exercicio4("Televisão", 300),
            new Exercicio4("Mousepad", 30),
            new Exercicio4("Pilha", 5)
        ));

        List<String> produtosEspc = produtos.stream()
            .filter(produto -> produto.getPreco() > 100)
            .sorted(Comparator.comparingDouble(Exercicio4::getPreco).reversed())
            .map(Exercicio4::getNome)
            .collect(Collectors.toList());

        double somaTotalJurados = produtos.stream()
            .filter(produto -> produto.getPreco() > 100)
            .map(Exercicio4::getPreco)
            .map(preco -> preco * 1.10)
            .reduce(0.0, (acumulador, preco) -> preco + acumulador);

        System.out.println(somaTotalJurados);
    }
}
