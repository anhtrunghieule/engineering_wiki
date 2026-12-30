#include <iostream>
using namespace std;

int biggest_odd_divisor(int n) {
    if (n % 2 == 1) {
        return n;
    }
    return biggest_odd_divisor(n / 2);
}
 
int main() {
    int n;
    cin >> n;
    cout << biggest_odd_divisor(n) << endl;
    return 0;
}