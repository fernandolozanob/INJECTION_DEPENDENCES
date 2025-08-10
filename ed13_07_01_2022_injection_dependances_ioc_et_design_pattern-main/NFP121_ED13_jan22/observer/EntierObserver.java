package observer;
import java.util.Observer;
import java.util.Observable;

public class EntierObserver implements Observer {
   
    private String nom;
    private Observable src;
    
    public void setNom(String nom) {
        this.nom=nom;
    }
    
    @Override
    public void update (Observable src, Object o) {
        System.out.println(nom + "src :"+src + "update");
        this.src=src;
    }
    
    public Observable getSource() {
        return src;
    }
}
