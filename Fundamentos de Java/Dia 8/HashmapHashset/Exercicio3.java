package HashmapHashset;
import java.util.HashMap;
public class Exercicio3 {
    HashMap<String, Double> alunos = new HashMap<>();

    public void adicionarAlunos(){

        alunos.put("Ramon", 7.5);
        alunos.put("Anivia", 6.4);
        alunos.put("Heimerdinger", 9.9);
        alunos.put("Viktor", 9.3);
        alunos.put("Ekko", 8.4);
    }

    public void exibirAlunos(){
        for(var aluno : alunos.entrySet()){
            System.out.println("Nome: " + aluno.getKey());
            System.out.println("Nota: " + aluno.getValue() + "\n");
        }
        System.out.println("Quantidade de alunos cadastrados: " + alunos.size());
    }

    public void verificarCadastro(String nome){
        if(alunos.containsKey(nome))
            System.out.println(nome + " está cadastrado!");
        else
            System.out.println(nome + " não está cadastrado...");
    }

    //Teste no Main
    /*Exercicio3 exercicio3 = new Exercicio3();

        exercicio3.adicionarAlunos();
        exercicio3.exibirAlunos();
        exercicio3.alunos.put("Ramon", 10.0);
        exercicio3.exibirAlunos();
        exercicio3.verificarCadastro("Karthus"); */
}
