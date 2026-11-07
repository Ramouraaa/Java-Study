import java.util.Scanner;
public class Scan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.print("Digite sua altura: ");
        double altura = scanner.nextDouble();

        System.out.print("Voce está estudando Java? ");
        boolean estudandoJava = scanner.nextBoolean();

        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Estudando Java: " + estudandoJava);

        scanner.close();

    }
}