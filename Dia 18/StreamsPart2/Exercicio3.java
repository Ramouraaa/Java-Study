package StreamsPart2;
public record Exercicio3(String nome, double nota) {
    
    public String getNome(){
        return nome;
    }

    public double getNota(){
        return nota;
    }

    //Teste no Main
    /*
    List<Exercicio3> alunos = new ArrayList<>(Arrays.asList(
        new Exercicio3("Ramon", 7),
        new Exercicio3("Subaru", 8),
        new Exercicio3("Emilia", 8),
        new Exercicio3("Echidna", 10),
        new Exercicio3("Goku", 2),
        new Exercicio3("Asta", 5)
    ));

    alunos.stream()
        .sorted(Comparator.comparingDouble(Exercicio3::getNota))
        .forEach(aluno -> System.out.println(aluno.getNome() + " - " + aluno.getNota())); */
}
