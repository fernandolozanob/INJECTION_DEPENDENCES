package observer;

import container.ApplicationContext;
import container.Factory;

public class EntierObserverTest extends junit.framework.TestCase {
    
    public void testUnEntierDeuxObservateurs() {
        ApplicationContext ctx = Factory.createApplicationContext("./observer/README.TXT");
        Entier entier = ctx.getBean("entier1");
        assertEquals(9, entier.getValeur());
        
        entier.setValeur(17);
        EntierObserver obs = ctx.getBean("observateur1");
        assertEquals(entier, obs.getSource());
        
        obs = ctx.getBean("observateur2");
        assertEquals(entier, obs.getSource());
        
    }
    
    public void testUnEntierAvecCommande() {
        ApplicationContext ctx = Factory.createApplicationContext("./observer/README.TXT");
        Entier entier = ctx.getBean("entier1");
        assertEquals(9, entier.getValeur());
        
        // Condition paire
        CommandeEntier cmd = ctx.getBean("CommandePlus1Paire");
        cmd.execute(entier);
        assertTrue(entier.getValeur()==9);
        
        //+1 sans condition
        CommandeEntier cmd2 = ctx.getBean("CommandePlus1");
        cmd2.execute(entier);
        assertTrue(entier.getValeur()==10);
        
        // Condition paire
        CommandeEntier cmd3 = ctx.getBean("CommandePlus2");
        cmd3.execute(entier);
        assertTrue(entier.getValeur()==12);
    }
    
    public void testUnEntierDeuxObservateursJson() {
        ApplicationContext ctx = Factory.createApplicationContext("./observer/observer.json");
        Entier entier = ctx.getBean("entier1");
        assertEquals(9, entier.getValeur());
        
        entier.setValeur(17);
        EntierObserver obs = ctx.getBean("observateur1");
        assertEquals(entier, obs.getSource());
        
        obs = ctx.getBean("observateur2");
        assertEquals(entier, obs.getSource());
        
    }
    
    public void testUnEntierAvecCommandeJson() {
        ApplicationContext ctx = Factory.createApplicationContext("./observer/observer.json");
        Entier entier = ctx.getBean("entier1");
        assertEquals(9, entier.getValeur());
        
        // Condition paire
        CommandeEntier cmd = ctx.getBean("CommandePlus1Paire");
        cmd.execute(entier);
        assertTrue(entier.getValeur()==9);
        
        //+1 sans condition
        CommandeEntier cmd2 = ctx.getBean("CommandePlus1");
        cmd2.execute(entier);
        assertTrue(entier.getValeur()==10);
        
        // Condition paire
        CommandeEntier cmd3 = ctx.getBean("CommandePlus2");
        cmd3.execute(entier);
        assertTrue(entier.getValeur()==12);
    }
   
}
