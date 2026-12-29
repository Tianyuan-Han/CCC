import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int h = input.nextInt();
        int M = input.nextInt();
        input.close();
        int t = 1;
        double A = 0;

        for (t = 1; t <= M; t++) {
            // A=−6t4 + ht3 + 2t2 + t
            A = -6 * Math.pow(t, 4) + h * Math.pow(t, 3) + 2 * Math.pow(t, 2) + t;
            if (A <= 0) {
                break;
            }
        }

        if (A > 0) {
            System.out.println("The balloon does not touch ground in the given time.");
        } else {
            System.out.println("The balloon first touches ground at hour:");
            System.out.println(t);
        }
    }
}