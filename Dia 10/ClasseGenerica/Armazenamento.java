package ClasseGenerica;
public class Armazenamento<T> {
    private T dado;

    public void setDado(T dado){
        this.dado = dado;
    }

    public T getDado(){
        return dado;
    }

    //Teste no Main
    /*  Armazenamento<String> armazenamentoNomes = new Armazenamento<>();
        Armazenamento<Integer> armazenamentoIdades = new Armazenamento<>();
        Armazenamento<Double> armazenamentoPrecos = new Armazenamento<>();

        armazenamentoNomes.setDado("Olá");
        System.out.println(armazenamentoNomes.getDado());

        armazenamentoPrecos.setDado(10.3);
        System.out.println(armazenamentoPrecos.getDado());

        armazenamentoIdades.setDado(21);
        System.out.println(armazenamentoIdades.getDado()); */
}
