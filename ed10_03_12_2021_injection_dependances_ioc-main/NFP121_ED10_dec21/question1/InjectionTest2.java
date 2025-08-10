package question1;

import java.util.*;
import java.io.*;
import java.lang.reflect.*;

public class InjectionTest2 extends junit.framework.TestCase{
 
  
  public void testTableArrayList() throws Exception{
    // Collection<Integer> c = new ArrayList<Integer>();
    // Table<Integer> table = new Table<Integer>();
    // table.setCapacite(4);
    // table.setListe(c);
    
    Table<Integer> table = (Table<Integer>)newInstance("question1.Table","question1/config2a.props");
      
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
      
    Table<Integer> table = (Table<Integer>)newInstance("question1.Table","question1/config2b.props");
    
    table.ajouter(4);table.ajouter(2);table.ajouter(2);table.ajouter(1);
    assertEquals("[1, 2, 4]",table.toString());
    table.ajouter(3);
    assertEquals("[1, 2, 3, 4]",table.toString());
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
