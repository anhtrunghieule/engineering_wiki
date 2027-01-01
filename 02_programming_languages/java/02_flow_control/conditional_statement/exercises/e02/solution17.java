import java.util.Scanner;

public class solution17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int x = sc.nextInt();
        if ((x % a == 0) && (x % b == 0)) {
            System.out.println("Both");
        } else if (x % a == 0) {
            System.out.println("Upan");
        } else if (x % b == 0) {
            System.out.println("Ipan");
        } else {
            System.out.println("No");
        }
        sc.close();
    }
}
