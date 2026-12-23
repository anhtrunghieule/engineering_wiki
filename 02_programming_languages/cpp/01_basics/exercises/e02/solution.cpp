#include <iostream>
#include <iomanip>
using namespace std;
 
int main() {
    double r;
    double pi = 3.14;
    cin >> r;
    double a = r * r * pi;
    double c = 2 * pi * r;
    cout << fixed << setprecision(2) << c << endl;
    cout << fixed << setprecision(2) << a << endl;
    return 0;
}