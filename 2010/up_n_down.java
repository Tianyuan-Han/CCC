import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        int d = input.nextInt();
        int s = input.nextInt();

        int round = s / (a + b);
        int nikky_len = round * (a - b);
        int remain = s % (a + b);
        if (remain <= a) {
            nikky_len += remain;
        } else {
            nikky_len += a;
            nikky_len -= remain - a;
        }

        round = s / (c + d);
        int byron_len = round * (c - d);
        remain = s % (c + d);
        if (remain <= c) {
            byron_len += remain;
        } else {
            byron_len += c;
            byron_len -= remain - c;
        }

        if (nikky_len > byron_len) {
            System.out.println("Nikky");
        } else if (nikky_len < byron_len) {
            System.out.println("Byron");
        } else {
            System.out.println("Tied");
        }

        input.close();
    }
}
