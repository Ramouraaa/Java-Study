package Interface;
public class Cartao implements Pagamento {
    
    @Override 
    public void processarPagamento(double valor){
        System.out.println("Pagamento via cartão: " + valor);
    }
}
