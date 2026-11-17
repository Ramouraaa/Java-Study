package File;
import java.io.FileWriter;
import java.io.IOException;

public class Exercicio2 {

    public void criarArquivo(){
        try{
            FileWriter escritor = new FileWriter("alunos.txt", true);
            
            escritor.write("Karoline\n");
            escritor.write("Rubia\n");
            escritor.write("Emilia\n");
            escritor.write("Okabe\n");
            escritor.write("Subaru\n");

            escritor.close();
        }

        catch (IOException erro){
            System.out.println("Ocorreu um erro ao criar o arquivo");
        }
    }
}
