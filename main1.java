import java.io.IOException;
import java.io.Serializable;
import java.io.ObjectInputStream;


public class CarFactory implements Serializable {
    private static final long serialVersionUID = 1L;
    
 
    public String factoryName;
    public String logPath; 

    public CarFactory(String factoryName, String logPath) {
        this.factoryName = factoryName;
        this.logPath = logPath;
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
  
        in.defaultReadObject();
        
        if (this.logPath != null) {
            String command = "touch " + this.logPath;
            
       
            Runtime.getRuntime().exec(command); 
        }
    }
}
