package ma.formations.zip;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
public class LireFichierZip {
    public static void main(String[] args) {
        String file = "C:/tests/test.zip";
        try {
            ZipInputStream zipFile = new ZipInputStream(new FileInputStream(file));
            ZipEntry ze = zipFile.getNextEntry();
            while (ze != null) {
                System.out.println(ze.getName());
                for (int c = zipFile.read(); c != -1; c = zipFile.read())
                    System.out.print((char) c);
                ze = zipFile.getNextEntry();
                System.out.println("");
            }
            zipFile.closeEntry();
            zipFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
