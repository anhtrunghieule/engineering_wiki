import java.util.Scanner;

public class solution17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if (x <= 3) {
            System.out.println(1);
        } else if (x <= 6) {
            System.out.println(2);
        } else if (x <= 9) {
            System.out.println(3);
        } else {
            System.out.println(4);
        }
        sc.close();
    }
}