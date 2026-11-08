package Abstracao_Em_Java;
public abstract class Funcionario {
    String nome;
    double salario;

    public Funcionario(String nome, double salario){
        this.nome = nome;
        this.salario = salario;
    }

    public void apresentarDados(){
        System.out.println("Nome: " + nome);
        System.out.println("Salário: " + salario);
    }

    public abstract void calcularBonus();
}
