package question1;

import java.util.*;
import java.io.*;
import java.lang.reflect.*;

public class InjectionTest extends junit.framework.TestCase{
 
  
  public void testTableArrayList() throws Exception{
    // Collection<Integer> c = new ArrayList<Integer>();
    // Table<Integer> table = new Table<Integer>();
    // table.setCapacite(4);
    // table.setListe(c);
    
    Table2<Integer> table = (Table2<Integer>)newInstance("question1/config1a.props");
	  
    table.ajouter(4);table.ajouter(2);table.ajouter(3);table.ajouter(1);
    assertEquals("[4, 2, 3, 1]",table.toString());
    try{
      table.ajouter(5);
      fail("Une exception doit être levée, la capacité de la table est atteinte...");
    }catch(Exception e){
    }
  }
	 
  public void testTableSet()throws Exception{
    // Collection<Integer> c = new TreeSet<Integer>();
    // Table<Integer> table = new Table<Integer>();
    // table.setCapacite(4);
    // table.setListe(c);
	  
    Table2<Integer> table = (Table2<Integer>)newInstance("question1/config1b.props");
    
    table.ajouter(4);table.ajouter(2);table.ajouter(2);table.ajouter(1);
    assertEquals("[1, 2, 4]",table.toString());
    table.ajouter(3);
    assertEquals("[1, 2, 3, 4]",table.toString());
  }	    
  
  private Object newInstance(String configFile) throws Exception {
      Properties props = new Properties();
      props.load(new FileInputStream(new File(configFile)));
      
      Class<?> cl1 = Class.forName(props.getProperty("classe.1"));
      Object cl1Inst = cl1.newInstance();
      
      Class<?> cl2 = Class.forName(props.getProperty("classe.2"));
      Object cl2Inst = cl2.newInstance();
      
      // setCapacite
      // classe du paramètre
      Class<?> cl1Set1ParamType = Class.forName(props.getProperty("classe.1.setter.1.paramType"));
      Method cl1Set1 = cl1.getMethod(props.getProperty("classe.1.setter.1"),cl1Set1ParamType);
      cl1Set1.invoke(cl1Inst,Integer.parseInt(props.getProperty("classe.1.setter.1.paramValue")));
      // setListe
      Class<?> cl1Set2ParamType = Class.forName(props.getProperty("classe.1.setter.2.paramType"));
      Method cl1Set2 = cl1.getMethod(props.getProperty("classe.1.setter.2"),cl1Set2ParamType);
      cl1Set2.invoke(cl1Inst,cl2Inst);
      return cl1Inst;
      
    }
  
}