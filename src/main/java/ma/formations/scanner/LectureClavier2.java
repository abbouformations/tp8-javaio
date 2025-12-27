package ma.formations.scanner;

import java.util.Scanner;

public class LectureClavier2 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Entrer deux chiffres :");
        int i1 = scanner.nextInt();
        int i2 = scanner.nextInt();
        int somme=i1+i2;
        System.out.println(i1 + "+"+i2+"=" + somme);
    }
}
