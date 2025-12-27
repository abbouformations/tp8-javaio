package ma.formations.inputstream;

import java.io.IOException;
import java.util.Properties;
import java.util.Set;

public class LirePropertiesFile {
    private static final String CONF_FILE="conf.properties";
    private Properties prop=new Properties();

    private void lire(String fileName) throws IOException {
        prop.load(this.getClass().getClassLoader().getResourceAsStream(fileName));
    }

    public static void main(String[] args) {
        LirePropertiesFile instance=new LirePropertiesFile();
        try {
            instance.lire(CONF_FILE);
            System.out.println("le contenu du fichier " + CONF_FILE + " est: ");
            Set<Object> keys=instance.prop.keySet();
            for (Object object : keys) {
                System.out.println(object + " " +
                        instance.prop.getProperty(object.toString()));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
