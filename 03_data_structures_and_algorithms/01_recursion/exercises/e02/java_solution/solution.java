import java.util.Scanner;

public class solution {
    public static int sum_even(int a[], int n) {
        if (n == 0) {
            if (a[n] % 2 == 0) {
                return a[n];
            } else {
                return 0;

            }
        }

        if (a[n] % 2 == 0) {
            return a[n] + sum_even(a, n - 1);
        } else {
            return sum_even(a, n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println(sum_even(a, n - 1));
        sc.close();
    }
}
