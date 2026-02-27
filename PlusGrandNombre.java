import java.util.Scanner;

public class PlusGrandNombre {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Entrez le premier nombre :");
        int nombre1 = scanner.nextInt();

        System.out.println("Entrez le deuxième nombre :");
        int nombre2 = scanner.nextInt();

        int plusGrand = (nombre1 > nombre2) ? nombre1 : nombre2;

        System.out.println("Le plus grand nombre est : " + plusGrand);

        scanner.close();
    }
}