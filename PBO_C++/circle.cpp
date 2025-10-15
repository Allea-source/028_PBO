#include <iostream>
#include <stdexcept>
#include <cmath>
using namespace std;

class Circle {
private:
    double radius;

public:
    // Konstruktor dengan validasi
    Circle(double radius) {
        if (radius < 0) {
            throw invalid_argument("Jari-jari harus >= 0");
        }
        this->radius = radius;
    }

    // Getter & Setter
    double getRadius() const { return radius; }

    void setRadius(double r) {
        if (r < 0) throw invalid_argument("Jari-jari harus >= 0");
        radius = r;
    }

    // Luas lingkaran
    double getArea() const {
        return M_PI * radius * radius;
    }

    // Keliling lingkaran
    double getCircumference() const {
        return 2 * M_PI * radius;
    }

    // Membuat lingkaran baru hasil skala
    Circle scale(double factor) const {
        if (factor < 0) throw invalid_argument("Skala harus >= 0");
        return Circle(radius * factor);
    }
};

int main() {
    double radius;
    cout << "Masukkan jari-jari: ";
    cin >> radius;

    Circle circle(radius);

    cout << "Luas = " << circle.getArea() << endl;
    cout << "Keliling = " << circle.getCircumference() << endl;

    Circle scaled = circle.scale(2.0);
    cout << "Luas setelah diskala 2.0 = " << scaled.getArea() << endl;

    return 0;
}
