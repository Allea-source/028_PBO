// File: TriangleOOP.cpp
#include <iostream>
#include <cmath>
#include <stdexcept>
using namespace std;

class Triangle {
private:
    double a, b, c;

    void validate(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0)
            throw invalid_argument("Sisi harus > 0");
        if (a + b <= c || a + c <= b || b + c <= a)
            throw invalid_argument("Sisi tidak membentuk segitiga valid");
    }

public:
    // Konstruktor
    Triangle(double a, double b, double c) {
        validate(a, b, c);
        this->a = a;
        this->b = b;
        this->c = c;
    }

    // Getter
    double getA() const { return a; }
    double getB() const { return b; }
    double getC() const { return c; }

    // Setter
    void setA(double a) { validate(a, b, c); this->a = a; }
    void setB(double b) { validate(a, b, c); this->b = b; }
    void setC(double c) { validate(a, b, c); this->c = c; }

    // Keliling
    double getPerimeter() const {
        return a + b + c;
    }

    // Luas (rumus Heron)
    double getArea() const {
        double s = getPerimeter() / 2.0;
        return sqrt(s * (s - a) * (s - b) * (s - c));
    }

    // Scale (return objek baru)
    Triangle scale(double factor) const {
        if (factor <= 0) throw invalid_argument("Skala harus > 0");
        return Triangle(a * factor, b * factor, c * factor);
    }

    void print() const {
        cout << "Triangle[a=" << a << ", b=" << b << ", c=" << c << "]" << endl;
    }
};

int main() {
    double a, b, c;
    cout << "Masukkan sisi a: ";
    cin >> a;
    cout << "Masukkan sisi b: ";
    cin >> b;
    cout << "Masukkan sisi c: ";
    cin >> c;

    try {
        Triangle t(a, b, c);

        cout << "Luas = " << t.getArea() << endl;
        cout << "Keliling = " << t.getPerimeter() << endl;

        Triangle scaled = t.scale(2.0);
        cout << "Luas setelah diskala 2.0 = " << scaled.getArea() << endl;

    } catch (const exception &e) {
        cerr << "Error: " << e.what() << endl;
    }

    return 0;
}
