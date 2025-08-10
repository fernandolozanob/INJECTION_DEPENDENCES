package observer;

public class OperationPlus implements Operation<Entier> {
    
    private int operande;
    
    public void setOperande (int operande) {
        this.operande=operande;
    }
    
    @Override
    public void execute(Entier e) {
        e.setValeur(e.getValeur()+operande);
    }
}
