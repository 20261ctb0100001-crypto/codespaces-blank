#include <iomanip>
#include <iostream>
using namespace std;

int main() {
    const double PI = 3.14159;
    double raio;
    cin >> raio;
    cout << fixed << setprecision(4);
    cout << "A=" << PI * raio * raio << '\n';
    return 0;
}
