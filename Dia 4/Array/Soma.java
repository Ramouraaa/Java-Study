package Array;
public class Soma {
    int[] numero = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};
    int resultado;

    public void somarNumeros(){
        for(int i = 0; i < numero.length; i++){
            resultado += numero[i];
        }

        System.out.println(resultado);
        resultado = 0;
    }
}
