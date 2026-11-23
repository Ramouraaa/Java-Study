package FileReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.IOException;

import java.util.Scanner;

public class Exercicio {
    

    public void lerArquivo(){
        try(BufferedReader leitor = new BufferedReader(new FileReader("alunos.txt"))){

            String linha;
            int quantidade = 0;


            while((linha = leitor.readLine()) != null){
                System.out.println(linha);
                quantidade++;
            }

            System.out.println("Linhas: " + quantidade);
        }
        
        catch(IOException erro){
            System.out.println("Error ao ler o arquivo");
        }

    }

    public void criarArquivo(){
        try(FileWriter escritor = new FileWriter("alunos.txt")){

            escritor.write("Emilia\n");
            escritor.write("Julius\n");
            escritor.write("Subaru\n");
        }

        catch(IOException erro){
            System.out.println("Ocorreu um error ao criar/escrever o arquivo");
        }
    }

    public void buscarAluno(){
        try(BufferedReader leitor = new BufferedReader(new FileReader("alunos.txt"))){

            Scanner scanner = new Scanner(System.in);
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            boolean cadastrado = false;
            String linha;

            while((linha = leitor.readLine()) != null){
                if(nome.equalsIgnoreCase(linha)){
                    cadastrado = true;
                }
            }

            if(cadastrado == true)
                System.out.println(nome + " está cadastrado");
            else
                System.out.println(nome + " não está cadastrado");
        }

        catch(IOException erro){
            System.out.println("Erro ao ler o arquivo");
        }
    }
}
