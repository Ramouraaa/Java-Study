package Interface;
public class Pix implements Pagamento {
    
    @Override 
    public void processarPagamento(double valor){
        System.out.println("Pagamento via Pix: " + valor);
    }

}
