import java.util.Scanner;

public class SommeDeuxNombres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Demande le premier nombre
        System.out.print("Entrez le premier nombre : ");
        int nombre1 = scanner.nextInt();

        // Demande le deuxième nombre
        System.out.print("Entrez le deuxième nombre : ");
        int nombre2 = scanner.nextInt();

        // Calcule la somme
        int somme = nombre1 + nombre2;

        // Affiche le résultat
        System.out.println("La somme de " + nombre1 + " et " + nombre2 + " est : " + somme);

        scanner.close();
    }
}