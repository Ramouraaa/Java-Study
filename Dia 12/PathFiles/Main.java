package PathFiles;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.Files;
import java.io.IOException;

public class Main {
    public static void main(String[] args){

        Exercicio arquivo = new Exercicio();

        arquivo.criarArquivo();
        arquivo.adicionarProdutos("Maçã", "Uva", "Chocolate");
        arquivo.listarProdutos();
        arquivo.deletarArquivo();

    }
}
