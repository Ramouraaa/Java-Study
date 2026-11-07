package Encapsulamento;
public class Funcionario {
    private String nome;
    private double salario;

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void aumentarSalario(double percentual) {
        if (percentual > 0)
            salario += salario * (percentual / 100);
        else
            System.out.println("Percentual inválido!");
    }
}
