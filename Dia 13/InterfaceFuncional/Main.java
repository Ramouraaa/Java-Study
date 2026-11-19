package InterfaceFuncional;
public class Main {
    public static void main(String[] args){
        Calculadora soma = (a, b) -> System.out.println(a + b);
        Calculadora subtracao = (a, b) -> System.out.println(a - b);
        Calculadora multiplicacao = (a, b) -> System.out.println(a * b);
        Calculadora divisao = (a, b) -> System.out.println(a / b);

        soma.calcular(10, 5);
        subtracao.calcular(15, 20);
        multiplicacao.calcular(10, 20);
        divisao.calcular(10, 2);

        

        Verificador verificador = (numero) ->{
            if(numero % 2 == 0)
                return true;
            else
                return false;
        };

        System.out.println(verificador.verificarPar(4));

        Mensagem mensagem = () -> System.out.println("Alerta de resenha!");
        mensagem.enviarMensagem();
    }
}
