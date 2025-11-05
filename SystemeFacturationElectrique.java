import java.util.*;
public class SystemeFacturationElectrique {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Entrez le nombre d’unités consommées : ");
        double Demande = scan.nextDouble();
        double Facture = 0, Taxe, FactureTotale;

        if (Demande <= 100) {
            Facture = Demande * 0.8;
        } else if (Demande <= 300) {
            Facture = 100 * 0.8 + (Demande - 100) * 1.2;
        } else {
            Facture = 100 * 0.8 + 200 * 1.2 + (Demande - 300) * 1.5;
        }

        Taxe = Facture * 0.10;
        FactureTotale = Facture + Taxe;

        System.out.println("Facture avant taxe : " + Facture + " MAD");
        System.out.println("Taxe (10%) : " + Taxe + " MAD");
        System.out.println("Facture totale : " + FactureTotale + " MAD");

        scan.close();
    }
}
