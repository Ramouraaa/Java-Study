package Array;
public class MaxMin {
    int[] numeros = {7, 2, 5, 14, 11, 3, 8, 4};
    private int maior;
    private int menor;

    public void maiorValor(){
        for(int i = 0; i < numeros.length; i++){
            if(i == 0)
                maior = numeros[0];
            if(numeros[i] > maior)
                maior = numeros[i];
        }

        System.out.println(maior);
    }

    public void menorValor(){
        for(int i = 0; i < numeros.length; i++){
            if(i == 0)
                menor = numeros[0];
            if(numeros[i] < menor)
                menor = numeros[i];
        }

        System.out.println(menor);
    }
}
