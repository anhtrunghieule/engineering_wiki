import java.util.Scanner;
public class solution {
    public static int biggest_odd_divisor(int n) {
        if (n % 2 == 1) {
            return n;
        }
        return biggest_odd_divisor(n / 2);
    }
    
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(biggest_odd_divisor(n));
        sc.close();
    }
}