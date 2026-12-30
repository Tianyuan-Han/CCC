import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the speed limit: ");
        int lim = input.nextInt();
        System.out.print("Enter the recorded speed of the car: ");
        int speed = input.nextInt();
        input.close();

        int over = speed - lim;

        if (1 <= over && over <= 20) {
            System.out.println("You are speeding and your fine is $100.");
        } else if (21 <= over && over <= 30) {
            System.out.println("You are speeding and your fine is $270.");
        } else if (over >= 31) {
            System.out.println("You are speeding and your fine is $500.");
        } else {
            System.out.println("Congratulations, you are within the speed limit!");
        }
    }
}