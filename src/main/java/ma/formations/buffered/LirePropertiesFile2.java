package ma.formations.buffered;

import java.io.*;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;

public class LirePropertiesFile2 {
    public static void main(String[] args) {
        ResourceBundle rb = PropertyResourceBundle.getBundle("paramconf");
        String fileLecture = rb.getString("file_lecture");
        String fileEcriture = rb.getString("file_ecriture");
        System.out.println(fileLecture);
        System.out.println(fileEcriture);
        // Pour lire dans le fichier
        File file = new File(fileLecture);
        FileReader fr;
        try {
            fr = new FileReader(file);
            BufferedReader bfr = new BufferedReader(fr);
            String line = bfr.readLine();
            while (line != null) {
                System.out.println(line);
                line = bfr.readLine();
            }
            // Pour écrire dans le fichier
            FileWriter frWrite = new FileWriter(fileEcriture);
            BufferedWriter bfrWrite = new BufferedWriter(frWrite);
            bfrWrite.write("sdsdsd");
            bfrWrite.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
