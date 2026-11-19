package DiretoriosCaminhos;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class Exercicio {
    
    public void criarDiretorio(String nome, boolean multiplos){
        try{
            Path caminho = Path.of(nome);

            if(Files.isDirectory(caminho))
                System.out.println("Esse diretório ja existe");

            else if(multiplos == true){
                Files.createDirectories(caminho);
                System.out.println("Diretórios criados!");
            }

            else{
                Files.createDirectory(caminho);
                System.out.println("Diretório criado!");
            }

        } 
        
        catch(IOException erro){
            System.out.println("Erro ao criar o diretório");

        }
    }

    public void criarArquivo(String diretorio, String nomeArquivo){
        try{
            Path pasta = Path.of(diretorio);
            Path arquivo = pasta.resolve(nomeArquivo);

            if(Files.exists(arquivo))
                System.out.println("Arquivo já existe");
            else{
                Files.createFile(arquivo);
                System.out.println(nomeArquivo + " foi criado no diretório " + pasta);
            }
        }

        catch(IOException erro){
            System.out.println("Error ao criar o arquivo");
        }
    }

    public void escreverArquivo(String diretorio, String nomeArquivo, String texto){
        try{
            Path pasta = Path.of(diretorio);
            Path arquivo = pasta.resolve(nomeArquivo);

            if(Files.exists(arquivo)){
                Files.writeString(arquivo, texto);
                System.out.println("Texto adicionado ao arquivo");
            }
            else
                System.out.println("Arquivo não existente");
        }

        catch(IOException erro){
            System.out.println("Erro ao escrever o arquivo");
        }
    }

    public void lerArquivo(String diretorio, String nomeArquivo){
        try{
            Path pasta = Path.of(diretorio);
            Path arquivo = pasta.resolve(nomeArquivo);

            if(Files.exists(arquivo)){
                System.out.println(Files.readString(arquivo));
            }
            else
                System.out.println("Arquivo não existente");
        }

        catch(IOException erro){
            System.out.println("Erro ao ler o arquivo");
        }
    }
}
