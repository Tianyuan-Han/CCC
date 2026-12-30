import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        String first_name = "";
        String second_name = "";
        int first_value = 0;
        int second_value = 0;

        for (int i = 0; i < n; i++) {
            String name = input.next();
            int R = input.nextInt();
            int S = input.nextInt();
            int D = input.nextInt();

            int value = 2 * R + 3 * S + D;

            if (value > first_value) {
                second_value = first_value;
                second_name = first_name;
                first_value = value;
                first_name = name;
            } else if (value > second_value) {
                second_value = value;
                second_name = name;
            }
        }

        if (first_value == second_value) {
            int result = first_name.compareTo(second_name);
            if (result > 0) {
                String tmp = first_name;
                first_name = second_name;
                second_name = tmp;
            }
        }
        System.out.println(first_name);
        System.out.println(second_name);
    }
}