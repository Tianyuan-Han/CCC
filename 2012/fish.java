import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int d1 = input.nextInt();
        int d2 = input.nextInt();
        int d3 = input.nextInt();
        int d4 = input.nextInt();
        input.close();

        if (d4 - d3 > 0 && d3 - d2 > 0 && d2 - d1 > 0) {
            System.out.println("Fish Rising");
        } else if (d4 - d3 < 0 && d3 - d2 < 0 && d2 - d1 < 0) {
            System.out.println("Fish Diving");
        } else if (d4 - d3 == 0 && d3 - d2 == 0 && d2 - d1 == 0) {
            System.out.println("Fish At Constant Depth");
        } else {
            System.out.println("No Fish");
        }
    }
}