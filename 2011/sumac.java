import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t1 = input.nextInt();
        int t2 = input.nextInt();
        input.close();
        int count = 2;

        while (t1 - t2 >= 0) {
            int tmp = t1;
            t1 = t2;
            t2 = tmp - t2;
            count++;
        }
        System.out.println(count);
    }
}