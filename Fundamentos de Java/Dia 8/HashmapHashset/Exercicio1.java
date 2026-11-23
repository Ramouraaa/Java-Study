package HashmapHashset;
import java.util.HashSet;
public class Exercicio1 {
    
    HashSet<String> nomes = new HashSet<>();

    public void adicionarNomes(){
        nomes.add("Ramon");
        nomes.add("Ragnar");
        nomes.add("Bel Veth");
        nomes.add("Kayn");
        nomes.add("Raahst");
        nomes.add("Ragnar");
    }

    public void exibirQuantidade(){
        System.out.println("Quantidade de nomes: " + nomes.size());
    }

    public void contemNome(String nome){
        if(nomes.contains(nome))
            System.out.println(nome + " está na lista!");
        else
            System.out.println("Não está na lista...");
    }

    //Teste no Main.java
    /*Exercicio1 exercicio1 = new Exercicio1();

    exercicio1.adicionarNomes();
    exercicio1.exibirQuantidade();
    exercicio1.contemNome("Karthus");
    exercicio1.contemNome("Ramon"); */
}
