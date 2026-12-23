#include <iostream>
#include <iomanip>
using namespace std;

int main () {
    int x, t;
    double a;
    cin >> x;
    cin >> a;
    cin >> t;
    double s = x * a + t;
    cout << fixed << setprecision(2) << s;
    return 0;
}