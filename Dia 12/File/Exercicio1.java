package File;
import java.io.File;
import java.io.IOException;

public class Exercicio1 {
    File teste = new File("teste.txt");

    public void criarArquivo(){
        try{
            File arquivo = new File("teste.txt");

            if(arquivo.createNewFile())
                System.out.println("Arquivo criado!");
            else
                System.out.println("Arquivo ja existente!");

        }
        catch (IOException erro){
            System.out.println("Ocorreu um erro ao criar o arquivo...");
        }
    }
}
