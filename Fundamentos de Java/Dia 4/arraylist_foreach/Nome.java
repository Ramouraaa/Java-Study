package arraylist_foreach;
import java.util.ArrayList;

public class Nome {
    ArrayList<String> nomes = new ArrayList<>();

    public void adicionarNomes(ArrayList<String> nomesAdicionados){
        for(int i = 0; i < nomesAdicionados.size(); i++){
            nomes.add(nomesAdicionados.get(i));
        }
    }

    public void exibirNomes(){
        for(String nome : nomes){
            System.out.println(nome);
        }
    }
}
