#include <iostream>
using namespace std;

int main() {
    int a, b, x;
    cin >> a >> b;
    cin >> x;
    if (x % a == 0 && x % b != 0) {
        cout << "Upan";
    }
    else if (x % a != 0 && x % b == 0) {
        cout << "Ipan";
    }
    else if (x % a == 0 && x % b == 0) {
        cout << "Both";
    }
    else {
        cout << "No";
    }
    return 0;
}