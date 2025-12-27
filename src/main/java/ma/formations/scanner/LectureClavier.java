package ma.formations.scanner;

import java.util.Scanner;

public class LectureClavier {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Entrer une chaine :");
        String line = scanner.nextLine();
        System.out.println("Valeur entrée : " + line);
    }
}
