package RecordsConstrutoresValidacoes;
public record Exercicio2(String nome, double preco) {

    public Exercicio2(String nome){
        this(nome, 0.0);

        if(preco < 0)
            throw new IllegalArgumentException("Preço inválido");
    }
}
