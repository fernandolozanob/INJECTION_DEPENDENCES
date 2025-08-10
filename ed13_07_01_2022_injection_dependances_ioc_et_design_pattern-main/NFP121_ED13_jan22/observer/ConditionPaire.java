package observer;

public class ConditionPaire implements Condition<Entier> {
    
    @Override
    public boolean estSatisfaite (Entier e) {
        return e.getValeur()%2 == 0;
    }
}

