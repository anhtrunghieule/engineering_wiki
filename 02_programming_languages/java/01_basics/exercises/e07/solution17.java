import java.util.Scanner;

public class solution17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double P = a + b + c;
        double p = P / 2;
        double S = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        System.out.printf("%.2f", P);
        System.out.print(" ");
        System.out.printf("%.2f", S);
        sc.close();
    }
}
