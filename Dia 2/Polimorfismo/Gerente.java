package Polimorfismo;
public class Gerente extends Funcionario{
    
    @Override 
    public void trabalhar(){
        System.out.println(nome + " está cuidando da gestão.");
    }
}
