package Array;
public class Nota {
    double[] notas = {6.5, 7.3, 8.2, 4.9, 5.8};

    public void exibirNotas(){
        for(int i = 0; i < notas.length; i++){
            System.out.println(notas[i]);
        }
    }
}
