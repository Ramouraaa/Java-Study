package Abstracao_Em_Java;
public class Desenvolvedor extends Funcionario {
    
    public Desenvolvedor(String nome, double salario){
        super(nome, salario);
    }

    public void calcularBonus(){
        salario += salario * (10.0 / 100);
    }
}
