import java.util.Scanner;
public class Exercicio2 {
    int[] numeros = new int[5];
    Scanner scanner = new Scanner(System.in);

    public void adicionarNumero(){
        try{
            System.out.println("Posicao: ");
            int indice = scanner.nextInt();

            System.out.println("Numero: ");
            int numero = scanner.nextInt();

            numeros[indice] = numero;

        } catch(ArrayIndexOutOfBoundsException error){
            System.out.println("Error posição inexistente");

        } finally {
            System.out.println("Codigo encerrado...");
        }
        
    }
}
