import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        int opção = -1;
        while(opção != 0) {
            System.out.println("1 - Adição");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");
            Scanner scanner = new Scanner(System.in);
            opção = scanner.nextInt();

            if(opção == 1) {
                System.out.print("Digite o primeiro número: ");
                double num1 = scanner.nextDouble();
                System.out.print("Digite o segundo número: ");
                double num2 = scanner.nextDouble();
                double resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
            } else if(opção == 2) {
                System.out.print("Digite o primeiro número: ");
                double num1 = scanner.nextDouble();
                System.out.print("Digite o segundo número: ");
                double num2 = scanner.nextDouble();
                double resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
            } else if(opção == 3) {
                System.out.print("Digite o primeiro número: ");
                double num1 = scanner.nextDouble();
                System.out.print("Digite o segundo número: ");
                double num2 = scanner.nextDouble();
                double resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
            } else if(opção == 4) {
                System.out.print("Digite o primeiro número: ");
                double num1 = scanner.nextDouble();
                System.out.print("Digite o segundo número: ");
                double num2 = scanner.nextDouble();
                if(num2 != 0) {
                    double resultado = num1 / num2;
                    System.out.println("Resultado: " + resultado);
                } else {
                    System.out.println("Erro: Divisão por zero não é permitida.");
                }
            } else if(opção == 0) {
                System.out.println("Saindo...");
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        }


    } 
}
