package TratamentoExcecao;
import java.util.Scanner;
public class Exercicio2 {
    int[] numeros = new int[5];
    Scanner scanner = new Scanner(System.in);

    public void adicionarNumero(){
        try{
            System.out.print("Posicao: ");
            int indice = scanner.nextInt();

            System.out.print("Numero: ");
            int numero = scanner.nextInt();



            numeros[indice] = numero;

        } catch(ArrayIndexOutOfBoundsException error){
            System.out.println("Error posição inexistente");

        } finally {
            System.out.println("Codigo encerrado...");
        }
        
    }
    
    //Teste no Main
    /* 
    Exercicio2 exercicio2 = new Exercicio2();

    exercicio2.adicionarNumero(); */
}
