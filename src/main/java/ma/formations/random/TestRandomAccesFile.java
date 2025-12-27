package ma.formations.random;

import java.io.RandomAccessFile;
public class TestRandomAccesFile {
    public static void main(String[] args) {

        try {
            //Pour écrire :
            RandomAccessFile out = new RandomAccessFile("monfichier.dat", "rw");
            for (int i = 0; i < 10; i++) {
                out.writeInt(i * 100);
            }
            out.close();
            //Pour lire :
            RandomAccessFile in = new RandomAccessFile("monfichier.dat", "rw");
            for (int i = 0; i < 10; i++) {
                System.out.println(in.readInt());
            }
            in.close();
            //Pour récupérer un enregistrement directement :
            System.out.println("L'enreistrement lu est :");
            RandomAccessFile anotherFile = new RandomAccessFile("monfichier.dat", "rw");
            // 5 représente le sixième enregistement puisque le premier commence à 0
            // 4 est la taille des données puisqu'elles sont des entiers de type int
            // (codé sur 4 octets)
            anotherFile.seek(5*4);
            System.out.println(anotherFile.readInt());
            anotherFile.close();
            //Pour Modifier un enregistrement directement :
            RandomAccessFile anotherFile2 = new RandomAccessFile("monfichier.dat", "rw");
            // 5 représente le sixième enregistement puisque le premier commence à 0
            // 4 est la taille des données puisqu'elles sont des entiers de type int
            // (codé sur 4 octets)
            anotherFile2.seek(5*4);
            anotherFile2.writeInt(777);
            anotherFile.close();
            //Pour lire :
            System.out.println("Lire après modification");
            RandomAccessFile in2 = new RandomAccessFile(
                    "monfichier.dat", "rw");
            for (int i = 0; i < 10; i++) {
                System.out.println(in2.readInt());
            }
            in.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
