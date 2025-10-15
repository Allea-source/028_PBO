// File: SphereOOP.cpp
#include <iostream>
#include <stdexcept>
#include <cmath>
using namespace std;

class Sphere {
private:
    double radius;

public:
    // Konstruktor dengan validasi sederhana
    Sphere(double r) {
        if (r < 0) throw invalid_argument("Jari-jari harus >= 0");
        radius = r;
    }

    // Getter/Setter
    double getRadius() const { return radius; }

    void setRadius(double r) {
        if (r < 0) throw invalid_argument("Jari-jari harus >= 0");
        radius = r;
    }

    // Luas permukaan bola
    double getSurfaceArea() const {
        return 4 * M_PI * radius * radius;
    }

    // Volume bola
    double getVolume() const {
        return (4.0 / 3.0) * M_PI * radius * radius * radius;
    }

    // Membuat bola baru hasil skala
    Sphere scale(double factor) const {
        if (factor <= 0) throw invalid_argument("Skala harus > 0");
        return Sphere(radius * factor);
    }

    void print() const {
        cout << "Sphere[radius=" << radius << "]" << endl;
    }
};

int main() {
    double r;
    cout << "Masukkan jari-jari: ";
    cin >> r;

    try {
        Sphere sphere(r);

        cout << "Luas Permukaan = " << sphere.getSurfaceArea() << endl;
        cout << "Volume = " << sphere.getVolume() << endl;

        Sphere scaled = sphere.scale(2.0);
        cout << "Volume setelah diskala 2.0 = " << scaled.getVolume() << endl;
    }
    catch (const exception& e) {
        cerr << "Error: " << e.what() << endl;
    }

    return 0;
}
