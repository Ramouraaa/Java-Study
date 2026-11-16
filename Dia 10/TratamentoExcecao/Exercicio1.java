package TratamentoExcecao;
public class Exercicio1 {

    public void divisao(int numero1, int numero2){
        try{
            int resultado = numero1 / numero2;

        } catch (ArithmeticException erro) {
            System.out.println("Error divisão por zero!");

        } finally {
            System.out.println("Codigo encerrado...");

        }

    }

    //Teste no Main
    /*
    Exercicio1 exercicio1 = new Exercicio1();

    exercicio1.divisao(10, 0); */
}
