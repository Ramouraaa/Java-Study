package StreamRevisao;
public record Exercicio3(String nome, double nota){

    public String getNome(){
        return nome;
    }

    public double getNota(){
        return nota;
    }

    //Teste no Main
    /*
         List<Exercicio3> alunos = new ArrayList<>(Arrays.asList(
            new Exercicio3("Ramon", 6.3),
            new Exercicio3("Goku", 3.2),
            new Exercicio3("Asta", 4.4),
            new Exercicio3("Okabe", 8.9),
            new Exercicio3("Subaru", 7.8)
        ));

        List<String> alunosAprovados = alunos.stream()
            .filter(aluno -> aluno.getNota() >= 7)
            .map(Exercicio3::getNome)
            .sorted()
            .collect(Collectors.toList());

        System.out.println(alunosAprovados); */
}