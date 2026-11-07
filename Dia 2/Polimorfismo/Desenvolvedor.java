package Polimorfismo;
public class Desenvolvedor extends Funcionario{
    
    @Override 
    public void trabalhar(){
        System.out.println(nome + " está programando.");
    }
}
