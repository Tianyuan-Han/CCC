import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("How many antennas?");
        Scanner input = new Scanner(System.in); 
        int antennas = input.nextInt();
        System.out.println("How many eyes?");
        int eyes = input.nextInt();
        input.close();

        /*TroyMartian, who has at least 3 antenna and at most 4 eyes;
        VladSaturnian, who has at most 6 antenna and at least 2 eyes;
        GraemeMercurian, who has at most 2 antenna and at most 3 eyes;
        */

        if (antennas >= 3 && eyes <= 4) {
            System.out.println("TroyMartian");
        } 
        
        if (antennas <= 6 && eyes >= 2) {
            System.out.println("VladSaturnian");
        } 
        
        if (antennas <= 2 && eyes <= 3) {
            System.out.println("GraemeMercurian");
        }

    }
}