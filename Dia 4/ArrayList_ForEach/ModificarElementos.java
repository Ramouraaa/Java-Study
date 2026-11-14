package arraylist_foreach;
import java.util.ArrayList;
public class ModificarElementos {

    ArrayList<Integer> numeros = new ArrayList<>();

    public ModificarElementos(ArrayList<Integer> numeros){
        this.numeros = numeros;
    }

    public void exibirNumeros(){
        for(int numero : numeros){
            System.out.println(numero);
        }
    }

    public void alterarNumero(int posicao, int valor){
        numeros.set(posicao, valor);
    }

    public void removerUltimoNumero(){
        numeros.removeLast();
    }
}
