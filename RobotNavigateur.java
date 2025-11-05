import java.util.*;

public class RobotNavigateur {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = 0;
        int y = 0;

        boolean comp = true;
        while (comp) {
            System.out.println("-----Mini commandes----");
            System.out.println("UP → +1 sur l’axe Y  ");
            System.out.println("DOWN → -1 sur l’axe Y  ");
            System.out.println("LEFT → -1 sur l’axe X   ");
            System.out.println("RIGHT → +1 sur l’axe X  ");
            System.out.println("OUT. Quitter ");
            System.out.println("entrez la commende :");
            String choix = scanner.nextLine();
            switch (choix) {
                case "UP":
                    y += 1;
                    break;

                case "DOWN":
                    y -= 1;
                    break;

                case "LEFT":
                    x -= 1 ;
                    break;

                case "RIGHT":
                    x += 1;
                    break;
                case "OUT":
                    System.out.println("À bientôt");
                    comp = false;
                    break;
                default:
                    System.out.println("choix invalid");
                    break;
            }
        }

        System.out.println("Position finale : ("+x+","+ y+")");
    }

}

