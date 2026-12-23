#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    double math, science, english;
    cin >> math;
    cin >> science;
    cin >> english;
    double sum = math + science + english;
    cout << fixed << setprecision(2) << sum;
    return 0;
}