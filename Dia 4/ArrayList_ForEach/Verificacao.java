package arraylist_foreach;
import java.util.ArrayList;
public class Verificacao {
    
    ArrayList<String> nomes = new ArrayList<>();

    public Verificacao(ArrayList<String> nomes){
        this.nomes = nomes;
    }

    public void contem(String nome){
        for(int i = 0; i < nomes.size(); i++){
            if(nome.equals(nomes.get(i)))
                System.out.println(nome + " está na lista!");
            
            else if(i == nomes.size() - 1)
                System.out.println(nome + " não está na lista!");

        }
    }
}
