package StreamReduce;
public record Exercicio4(String nome, double nota) {
    
    public double getNota(){
        return nota;
    }

    //Teste no Main
    /*
        List<Exercicio4> alunos = new ArrayList<>(Arrays.asList(
            new Exercicio4("Ramon", 6.2),
            new Exercicio4("Emilia", 7.4),
            new Exercicio4("Subaru", 7.8),
            new Exercicio4("Goku", 4.1),
            new Exercicio4("Okabe", 8.6)
        ));

        double somaNotas = alunos.stream()
            .map(Exercicio4::getNota)
            .reduce(0.0, (acumulador, aluno) -> aluno + acumulador);

        System.out.println(somaNotas); */
}
