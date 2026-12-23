import java.util.Scanner; // 1. Import the Scanner class

public class Main {
    public static void main(String[] args) {
        // 2. Create a Scanner object to read from the keyboard
        Scanner scanner = new Scanner(System.in);
        int count = 0;

        // System.out.print("Enter an integer: ");
        
        // 3. Read the integer input
        int number = scanner.nextInt();

        for (int l = 0; l <= 5; l++) {
            for (int r = 0; r <=5; r++) {
                if (l >= r && l + r == number) {
                    count++;
                }
            }
        }

        System.out.println(count);
        // 4. Close the scanner when done
        scanner.close();
    }
}
