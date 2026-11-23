package HashmapHashset;
import java.util.HashSet;
public class Exercicio2 {
    HashSet<Integer> numeros = new HashSet<>();

    public Exercicio2(int numero1, int numero2, int numero3, int numero4, int numero5, 
        int numero6, int numero7, int numero8, int numero9, int numero10){

        numeros.add(numero1);
        numeros.add(numero2);
        numeros.add(numero3);
        numeros.add(numero4);
        numeros.add(numero5);
        numeros.add(numero6); 
        numeros.add(numero7);
        numeros.add(numero8);
        numeros.add(numero9);
        numeros.add(numero10);
    }

    public void removerNumeros(int numero1, int numero2, int numero3){
        if(numeros.contains(numero1))
            numeros.remove(numero1);
        if(numeros.contains(numero2))
            numeros.remove(numero2);
        if(numeros.contains(numero3))
            numeros.remove(numero3);
    }

    public void exibirNumeros(){
        System.out.println(numeros);
    }

    //Teste Main
    /*Exercicio2 exercicio2 = new Exercicio2(6, 5, 4, 3, 2, 1, 7, 8, 9, 10);

        exercicio2.exibirNumeros();
        exercicio2.removerNumeros(3, 5, 11);
        exercicio2.exibirNumeros(); */
}
