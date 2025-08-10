package observer;

public class CommandeEntier extends Command<Entier> {
    
    
    public void execute(Entier e)  {
        if(getOperation()!=null && getCondition() != null && getCondition().estSatisfaite(e))
            getOperation().execute(e);
    }
}
