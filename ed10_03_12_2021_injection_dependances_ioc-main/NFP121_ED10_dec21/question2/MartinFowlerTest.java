package question2;

import java.util.*;
import java.io.*;
import java.lang.reflect.*;

public class MartinFowlerTest extends junit.framework.TestCase{

	
    public void testSergioLeone() throws Exception{
        // MovieLister lister = new MovieLister();
        // ColonMovieFinder finder = new ColonMovieFinder();
        // finder.setFilename("movie1.txt");
        // lister.setFinder(finder);
        
        MovieLister lister =  (MovieLister)newInstance("question2.MovieLister","question2/config3a.props");

        List<Movie> movies = lister.moviesDirectedBy("Sergio Leone");
        assertEquals("Once Upon a Time in the West",movies.get(0).getTitle());

    }

    private Object newInstance(String objectClass, String configFile) throws Exception {
        Class<?> classe = null;
        Object instance= null;

        Properties props = new Properties();
        props.load(new FileInputStream(new File(configFile)));

        if(beanMap == null)
            beanMap = getBeanMap(props);

        String prefix = null;    
        Set<String> keySet = beanMap.keySet();

        for(String key : keySet) {
            if( (beanMap.get(key)).getClass().getName().equals(objectClass)) {
                instance = beanMap.get(key);
                classe = instance.getClass();
                prefix=props.getProperty(key);
                //
                System.out.println("instance class = "+classe.getName());
            }
        }
        if(prefix == null) 
            throw new RuntimeException("objectClass does not match with any bean class");
        //    
        System.out.println("prefix="+prefix);

        int indexProperty = 1;
        String propertyName = props.getProperty(prefix+".property."+indexProperty);
        //
        System.out.println("propertyName="+propertyName);
        while(propertyName!=null){        
	    Object implementation = null;
            propertyName = props.getProperty(prefix+".property."+indexProperty);
            String propertyParam = props.getProperty(prefix+".property."+indexProperty+".param");
            //
            System.out.println("propertyParam="+propertyParam);
            
            //Added on top of question1
            for(String key : keySet) {
                if(props.getProperty(key).equals(propertyParam)) {
					// Le paramètre est un BEAN :  on l'instancie de façon récursive
                    String objClass =props.getProperty(propertyParam+".class");
                     System.out.println("objClass="+objClass);
                    implementation = newInstance(objClass,configFile);
                }
            }
            try {
                if (! isPrimitive(propertyParam) && implementation==null) {
                    Class<?> impl = Class.forName(propertyParam);
                    implementation = impl.newInstance();
                }
            }catch (ClassNotFoundException e) {
                System.out.println("not primitive type, impl param="+propertyParam);
                implementation=propertyParam;
            }

            String propertyValue = props.getProperty(prefix+".property."+indexProperty+".param.value");
            if(propertyValue != null) {
                Method m = map.get(primitiveType(propertyParam));
                implementation = m.invoke(null,propertyValue);
            }

            try{                
                String prop = Character.toUpperCase(propertyName.charAt(0)) + propertyName.substring(1);
                Method setter  = findMethod(classe,"set"+prop);                 
                // exécution du setter
                setter.invoke(instance, implementation);
                System.out.println("setter="+setter+" ... done");
            } catch(Exception e){
                e.printStackTrace();
            }
            indexProperty++;
            propertyName = props.getProperty(prefix+".property."+indexProperty);
        }   
        return instance;
    }

    private Map getBeanMap(Properties props) {
        Map<String,Object> beanMap = new HashMap<>();
        int indexBean=1;
        String beanName = props.getProperty("bean.id." +indexBean);
        System.err.println("beanName : "+beanName);
        while(beanName!=null){ 
            String className = props.getProperty(beanName+".class");
            System.err.println("className : "+className);
            Class<?> beanClass = null;
            try{
                beanClass = Class.forName(className);
            }catch(ClassNotFoundException e){
                throw new RuntimeException(className + " ClassNotFoundException");
            }
            try{
                beanMap.put("bean.id." +indexBean,beanClass.newInstance());
            }catch(InstantiationException | IllegalAccessException e){
                throw new RuntimeException(className + " "+e.getClass());
            }
            indexBean++;
            beanName = props.getProperty("bean.id." +indexBean);
        }
        return beanMap;
    }

    private Method findMethod(Class<?> objectClass,String methodName) {
        for(Method m : objectClass.getMethods()){
            if(m.getName().equals(methodName)){    // même nom
                if((m.getParameterTypes().length==1))// un setter a une arité de 1
                    return m;
            }
        }
        return null;
    }

    private boolean isPrimitive(String classe) {
        for(Class<?> cl : map.keySet()) {
            if(cl.toString().equals(classe)) {
                return true;
            }
        }
        return false;
    }

    private Class<?> primitiveType(String classe) {
        for(Class<?> cl : map.keySet()) {
            if(cl.toString().equals(classe))
                return cl;
        }
        return null;
    }

    private static Map<Class<?>, Method> map;
    private static Map beanMap = null;

    static{
        try{
            map = new HashMap<Class<?>, Method>();
            map.put(int.class, Integer.class.getMethod("parseInt",String.class));
            map.put(double.class, Double.class.getMethod("parseDouble",String.class));
            map.put(boolean.class, Boolean.class.getMethod("parseBoolean",String.class));         
        }catch(NoSuchMethodException e){
            e.printStackTrace();
        }
    }
  
}

