import java.util.Scanner;

public class solution17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double math = sc.nextDouble();
        double science = sc.nextDouble();
        double en = sc.nextDouble();
        double total = math + science + en;
        System.out.printf("%.2f%n", total);
        sc.close();
    }
}
