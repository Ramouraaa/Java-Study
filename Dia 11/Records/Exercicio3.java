package Records;
public record Exercicio3(String nome, String cargo, double salario) {
    
    public void exibirInformacoes(){
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: " + salario + "R$");
    }

    //Teste no Main
    /*
        Exercicio3 funcionario = new Exercicio3("Ramon", "Desenvolvedor Back-end", 3420.34);
        funcionario.exibirInformacoes(); */
}
