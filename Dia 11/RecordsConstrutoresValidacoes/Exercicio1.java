package RecordsConstrutoresValidacoes;
public record Exercicio1(String nome, int idade){
    
    public Exercicio1{
        if(nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome inválido");

        if(idade < 0)
            throw new IllegalArgumentException("Idade inválida");
    }
}
