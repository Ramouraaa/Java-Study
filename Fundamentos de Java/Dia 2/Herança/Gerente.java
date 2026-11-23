package Herança;
public class Gerente extends Funcionario {

    public Gerente(String nome, int salario){
        super(nome, salario);
    }

    public void administrarEquipe(){
        System.out.println(nome + " está administrando a equipe...");
    }
}
