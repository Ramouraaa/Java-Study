package Optional;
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
            new Exercicio3("Ramon", 6.4),
            new Exercicio3("Okabe", 8.7),
            new Exercicio3("Asta", 4.5),
            new Exercicio3("Goku", 3.1),
            new Exercicio3("Kurisu", 9.9)
        ));

        Optional<Exercicio3> superAluno = alunos.stream()
            .filter(aluno -> aluno.getNota() == 10)
            .findFirst();

        superAluno.ifPresentOrElse(
            aluno -> System.out.println(aluno.getNome() + " - " + aluno.getNota()), () 
            -> System.out.println("Aluno nao encontrado")); */
}
