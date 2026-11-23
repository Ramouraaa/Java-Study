package TratamentoExcecao;
import java.util.Scanner;
public class Exercicio3 {
    int numero;
    Scanner scanner = new Scanner(System.in);
    
    public void numeroValor(){
        try{
            System.out.print("Número: ");
            numero = Integer.parseInt(scanner.nextLine());

        } catch (NumberFormatException erro){
            System.out.println("Error: valor não valido, digite númerais!");
        }
    }

    //Teste no Main
    /*
    Exercicio3 exercicio3 = new Exercicio3();

    exercicio3.numeroValor(); */
}
