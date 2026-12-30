#include <iostream>
using namespace std;

int sum_even (int a[], int n) {
    if (n == 0) {
        if (a[n] % 2 == 0) {
            return a[0];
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

int main() {
    int n;
    cin >> n;
    int a[n];
    for (int i = 0; i < n; i++) {
        cin >> a[i];
    }
    cout << sum_even(a, n - 1) << endl;
    return 0;
}