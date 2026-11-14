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
    }

    public void alterarNota(String nome, double nota){

        if(alunoCadastrado(nome, nota))
            alunos.put(nome, nota);
    }

    public boolean alunoCadastrado(String nome, double nota){

        if(alunos.containsKey(nome)){
            if(nota.)
                System.out.println(nome + " está cadastrado!");   
            return true;
        }
        else{
            System.out.println("Aluno não cadastrado...");
            return false;
        }
    }

}
