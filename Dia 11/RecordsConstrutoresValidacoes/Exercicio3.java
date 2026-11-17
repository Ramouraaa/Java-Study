package RecordsConstrutoresValidacoes;
public record Exercicio3(String nome, String cargo, double salario) {
    
    public Exercicio3{
        if(nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome inválido");

        if(cargo == null || cargo.isBlank())
            throw new IllegalArgumentException("Cargo inválido");

        if(salario < 0)
            throw new IllegalArgumentException("Salário inválido");
    }

    public double salarioAnual(){
        return salario * 12;
    }
}
