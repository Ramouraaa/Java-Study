package PathFiles;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.io.IOException;

public class Exercicio {
    Path caminho = Path.of("produtos.txt");

    public void criarArquivo(){

        try{
            if(Files.exists(caminho))
                System.out.println("Arquivo ja existente");

            else{
                Files.createFile(caminho);
                System.out.println("Arquivo " + caminho + " foi criado!");
            }
        }

        catch(IOException erro){
            System.out.println("Ocorreu um erro!");
        }
    }

    public void adicionarProdutos(String nome1, String nome2, String nome3){
        try{
            Files.writeString(caminho, nome1 + "\n" + nome2+ "\n" + nome3, StandardOpenOption.APPEND);
        }

        catch(IOException erro){
            System.out.println("Ocorreu um erro!");
        }
    }

    public void listarProdutos(){
        try{
            System.out.println(Files.readString(caminho));
        }

        catch(IOException erro){
            System.out.println("Ocorreu um erro ao ler o arquivo");
        }
    }

    public void deletarArquivo(){
        try{
            if(Files.exists(caminho))
                Files.delete(caminho);
            else
                System.out.println("Não existe arquivo para deletar");

        }

        catch(IOException erro){
            System.out.println("Erro ao deletar o arquivo");
        }
    }
}
