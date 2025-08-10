package question2;

import java.util.*;
import java.io.*;
import java.lang.reflect.*;

public class MartinFowlerTest1 extends junit.framework.TestCase{

    
    public void testSergioLeone() throws Exception{
        // MovieLister lister = new MovieLister();
        // ColonMovieFinder finder = new ColonMovieFinder();
        // finder.setFilename("movie1.txt");
        // lister.setFinder(finder);
        
        MovieLister lister =  (MovieLister)newInstance("question2/config3b.props");

        List<Movie> movies = lister.moviesDirectedBy("Sergio Leone");
        assertEquals("Once Upon a Time in the West",movies.get(0).getTitle());

    }
    
    private Object newInstance(String configFile) throws Exception {
      Properties props = new Properties();
      props.load(new FileInputStream(new File(configFile)));
      
      Class<?> cl1 = Class.forName(props.getProperty("classe.1"));
      Object cl1Inst = cl1.newInstance();
      
      Class<?> cl2 = Class.forName(props.getProperty("classe.2"));
      Object cl2Inst = cl2.newInstance();
      // setFilename
      Class<?> cl2Set1ParamType = Class.forName(props.getProperty("classe.2.setter.1.paramType"));
      Method cl2Set1 = cl2.getMethod(props.getProperty("classe.2.setter.1"),cl2Set1ParamType);
      cl2Set1.invoke(cl2Inst,props.getProperty("classe.2.setter.1.paramValue"));
      // setFinder
      Class<?> cl1Set1ParamType = Class.forName(props.getProperty("classe.1.setter.1.paramType"));
      Method cl1Set1 = cl1.getMethod(props.getProperty("classe.1.setter.1"),cl1Set1ParamType);
      cl1Set1.invoke(cl1Inst,cl2Inst);
      
      return cl1Inst;
      
    }

    
  
}

