package arraylist_foreach;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        ArrayList<Aluno> alunos = new ArrayList<>();

        alunos = adicionarAlunos(alunos);
        exibirAlunos(alunos);
    }

    public static ArrayList<Aluno> adicionarAlunos(ArrayList<Aluno> alunos){
        String nome;
        double nota;
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.print("Nome: ");
            nome = scanner.nextLine();

            if(nome.equals("0"))
                break;

            System.out.print("Nota: ");
            nota = scanner.nextDouble();

            scanner.nextLine();

            alunos.add(new Aluno(nome, nota));
        }

        return alunos;
    }

    public static void exibirAlunos(ArrayList<Aluno> alunos){
        System.out.println("- - Lista de alunos - -");
        for(Aluno aluno : alunos){
            System.out.println("Aluno: " + aluno.nome);
            System.out.println("Nota: " + aluno.nota);
        }
    }
}
