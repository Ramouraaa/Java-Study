package InterfaceFuncionalNativa;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        
        Predicate<Integer> numeroPositivo = numero -> numero >= 0;
        System.out.println(numeroPositivo.test(-5)); 

        Function<String, String> nomeMaiusculo = nome -> nome.toUpperCase();
        System.out.println(nomeMaiusculo.apply("Ramon"));
        
        Consumer<String> produtos = nome -> System.out.println("Produto cadastrado: " + nome);
        produtos.accept("Xícara");

        Supplier<Double> fornecedor = () -> Math.random() * 101;
        System.out.println(fornecedor.get());

        ArrayList<String> nomes = new ArrayList<>(Arrays.asList("Ramon", "Emilia", "Okabe", "Subaru", "Garfield"));
        Consumer<ArrayList<String>> enviarNomes = nomesLista -> System.out.println(nomesLista);
        enviarNomes.accept(nomes);
    }
}
