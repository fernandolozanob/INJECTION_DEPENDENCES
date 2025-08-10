package observer;

public class Vrai implements Condition<Entier> {
    
    @Override
    public boolean estSatisfaite (Entier e) {
        return true;
    }
    
}
