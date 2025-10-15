// File: ConeOOP.cpp
#include <iostream>
#include <stdexcept>
#include <cmath>
using namespace std;

class Cone {
private:
    double radius;
    double height;

public:
    // Konstruktor dengan validasi sederhana
    Cone(double r, double h) {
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

    // Garis pelukis
    double getSlantHeight() const {
        return sqrt(radius * radius + height * height);
    }

    // Luas permukaan kerucut
    double getSurfaceArea() const {
        return M_PI * radius * radius + M_PI * radius * getSlantHeight();
    }

    // Volume kerucut
    double getVolume() const {
        return (1.0 / 3.0) * M_PI * radius * radius * height;
    }

    // Membuat kerucut baru hasil skala
    Cone scale(double factor) const {
        if (factor <= 0) throw invalid_argument("Skala harus > 0");
        return Cone(radius * factor, height * factor);
    }

    void print() const {
        cout << "Cone[radius=" << radius << ", height=" << height << "]" << endl;
    }
};

int main() {
    double r, h;
    cout << "Masukkan jari-jari: ";
    cin >> r;
    cout << "Masukkan tinggi: ";
    cin >> h;

    try {
        Cone cone(r, h);

        cout << "Luas Permukaan = " << cone.getSurfaceArea() << endl;
        cout << "Volume = " << cone.getVolume() << endl;
        cout << "Garis Pelukis = " << cone.getSlantHeight() << endl;

        Cone scaled = cone.scale(2.0);
        cout << "Volume setelah diskala 2.0 = " << scaled.getVolume() << endl;
    }
    catch (const exception& e) {
        cerr << "Error: " << e.what() << endl;
    }

    return 0;
}
