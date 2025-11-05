import java.util.*;

public class PlanDeRepartitionSalle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le nombre d’étudiants : ");
        int N = scanner.nextInt();

        System.out.print("Entrez le nombre de bancs : ");
        int M = scanner.nextInt();

        int capaciteTotale = M * 2;

        if (N > capaciteTotale) {
            System.out.println("le nombre d’étudiants dépasse la capacité totale (" + capaciteTotale + ").");
        }

        int etudiant = 1;

        for (int i = 1; i <= M; i++) {
            System.out.print("Banc " + i + " : ");

            if (etudiant <= N) {
                System.out.print("Étudiant " + etudiant);
                etudiant++;
            }

            if (etudiant <= N) {
                System.out.print(", Étudiant " + etudiant);
                etudiant++;
            }

            System.out.println();
        }
        if (etudiant <= N) {
            System.out.print("Les étudiants sans place : ");
            for (int i = etudiant; i <= N; i++) {
                System.out.print("Étudiant " + i + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}
