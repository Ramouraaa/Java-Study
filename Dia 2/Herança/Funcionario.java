package Herança;
public class Funcionario {
    String nome;
    int salario;

    public Funcionario(String nome, int salario){
        this.nome = nome;
        this.salario = salario;
    }

    public void trabalhar() {
        System.out.println(nome + " está trabalhando.");
    }
}
