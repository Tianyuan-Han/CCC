import java.util.Scanner;

public class Main {
    public static int[][] plan = {
            {0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 1, 0, 1, 0, 1, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };
    public static int cur_x = -1;
    public static int cur_y = -5;

    private static boolean move(char dir, int num) {
        int bias_x = 3;
        int bias_y = 1;
        boolean isDanger = false;

        cur_x += bias_x;
        cur_y = -cur_y - 1;

        switch (dir) {
            case 'u':
                for (int i = 0; i < num; i++) {
                    if (plan[cur_x][cur_y] == 1) {
                        isDanger = true;
                    } else {
                        plan[cur_x][cur_y] = 1;
                    }
                    cur_y--;
                }
                break;
            case 'd':
                for (int i = 0; i < num; i++) {
                    if (plan[cur_x][cur_y] == 1) {
                        isDanger = true;
                    } else {
                        plan[cur_x][cur_y] = 1;
                    }
                    cur_y++;
                }
                break;
            case 'l':
                for (int i = 0; i < num; i++) {
                    System.out.println(cur_x + " " + cur_y);
                    if (plan[cur_x][cur_y] == 1) {
                        isDanger = true;
                    } else {
                        plan[cur_x][cur_y] = 1;
                    }
                    cur_x--;
                }
                break;
            case 'r':
                for (int i = 0; i < num; i++) {
                    if (plan[cur_x][cur_y] == 1) {
                        isDanger = true;
                    } else {
                        plan[cur_x][cur_y] = 1;
                    }
                    cur_x++;
                }
                break;
        }

        cur_x -= bias_x;
        cur_y = -cur_y - 1;
        if (isDanger) {
            System.out.println(cur_x + " " + cur_y + " " + "DANGER");
        } else {
            System.out.println(cur_x + " " + cur_y + " " + "safe");
        }

        return isDanger;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char dir = input.next().charAt(0);
        int num = input.nextInt();

        while (dir != 'q') {
            boolean isDanger = move(dir, num);
            if (isDanger) {
                break;
            }
            
            dir = input.next().charAt(0);
            num = input.nextInt();
        }
        
        input.close();
    }
}