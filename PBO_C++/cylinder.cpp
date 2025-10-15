// File: CylinderOOP.cpp
#include <iostream>
#include <stdexcept>
#include <cmath>
using namespace std;

class Cylinder {
private:
    double radius;
    double height;

public:
    // Konstruktor dengan validasi sederhana
    Cylinder(double r, double h) {
        if (r < 0 || h < 0) throw invalid_argument("Jari-jari dan tinggi harus >= 0");
        radius = r;
        height = h;
    }

    // Getter/Setter
    double getRadius() const { return radius; }
    double getHeight() const { return height; }

    void setRadius(double r) {
        if (r < 0) throw invalid_argument("Jari-jari harus >= 0");
        radius = r;
    }

    void setHeight(double h) {
        if (h < 0) throw invalid_argument("Tinggi harus >= 0");
        height = h;
    }

    // Luas permukaan silinder
    double getSurfaceArea() const {
        return 2 * M_PI * radius * (radius + height);
    }

    // Volume silinder
    double getVolume() const {
        return M_PI * radius * radius * height;
    }

    // Membuat silinder baru hasil skala
    Cylinder scale(double factor) const {
        if (factor <= 0) throw invalid_argument("Skala harus > 0");
        return Cylinder(radius * factor, height * factor);
    }

    void print() const {
        cout << "Cylinder[radius=" << radius << ", height=" << height << "]" << endl;
    }
};

int main() {
    double r, h;
    cout << "Masukkan jari-jari: ";
    cin >> r;
    cout << "Masukkan tinggi: ";
    cin >> h;

    try {
        Cylinder cylinder(r, h);

        cout << "Luas Permukaan = " << cylinder.getSurfaceArea() << endl;
        cout << "Volume = " << cylinder.getVolume() << endl;

        Cylinder scaled = cylinder.scale(2.0);
        cout << "Volume setelah diskala 2.0 = " << scaled.getVolume() << endl;
    }
    catch (const exception& e) {
        cerr << "Error: " << e.what() << endl;
    }

    return 0;
}
