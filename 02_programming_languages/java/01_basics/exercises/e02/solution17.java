import java.util.Scanner;

public class solution17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double pi = 3.14;
        double r = sc.nextDouble();
        double c = 2 * r * pi;
        double a  = r * r * pi;
        System.out.printf("%.2f%n", c);
        System.out.printf("%.2f%n", a);
        sc.close();
    }
}
