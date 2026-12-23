#include <iostream>
using namespace std;

int main() {
    int x, r; 
    cin >> x;
    while (x > 0) {
        r += x % 10;
        x /= 10;
    }
    cout << r % 10;
    return 0;
}