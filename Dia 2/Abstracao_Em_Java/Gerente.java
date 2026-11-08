package Abstracao_Em_Java;
public class Gerente extends Funcionario{
    
    public Gerente(String nome, double salario){
        super(nome, salario);
    }

    public void calcularBonus(){
        salario += salario * (15.0 / 100);
    }
}
