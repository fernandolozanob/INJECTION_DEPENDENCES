package observer;

import java.util.Observable;
import java.util.Observer;

public class Entier extends Observable {
    
    private int valeur;
    
    public int getValeur() {
        return this.valeur;        
    }
    
    public void setValeur(int valeur) {
        this.valeur=valeur;      
        setChanged();
        notifyObservers(this);
    }
    
    public void setObserver(Observer obs) {
        addObserver(obs);
    }
    
    public String toString() {
        return "<Entier "+this.valeur + ">";
    }
}
