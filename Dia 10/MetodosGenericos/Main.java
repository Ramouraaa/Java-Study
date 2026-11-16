package MetodosGenericos;
public class Main {
    public static void main(String[] args){

        exibirValor(10);
        String nome = retornarValor("Ramon");
        double altura = retornarValor(1.73);
        int idade = retornarValor(21);

        comparar(10, 10);
        exibirArray(new Integer[] {2, 6, 8, 10});
    }

    public static <T> void exibirValor(T valor){
        System.out.println(valor);
    }

    public static <T> T retornarValor(T valor){
        return valor;
    }

    public static <T> void comparar(T valor1, T valor2){
        if(valor1.equals(valor2))
            System.out.println("São iguais");
        else
            System.out.println("Valores se divergem");
    }

    public static <T> void exibirArray(T[] elementos){
        for(T elemento : elementos){
            System.out.println(elemento);
        }
    }
}
