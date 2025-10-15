// File: CuboidOOP.cpp
#include <iostream>
#include <stdexcept>
using namespace std;

class Cuboid {
private:
    double length, width, height;

public:
    // Konstruktor dengan validasi
    Cuboid(double l, double w, double h) {
        if (l < 0 || w < 0 || h < 0) 
            throw invalid_argument("Panjang, lebar, dan tinggi harus >= 0");
        length = l;
        width = w;
        height = h;
    }

    // Getter/Setter
    double getLength() const { return length; }
    double getWidth() const { return width; }
    double getHeight() const { return height; }

    void setLength(double l) {
        if (l < 0) throw invalid_argument("Panjang harus >= 0");
        length = l;
    }
    void setWidth(double w) {
        if (w < 0) throw invalid_argument("Lebar harus >= 0");
        width = w;
    }
    void setHeight(double h) {
        if (h < 0) throw invalid_argument("Tinggi harus >= 0");
        height = h;
    }

    // Luas permukaan balok
    double getSurfaceArea() const {
        return 2 * (length * width + length * height + width * height);
    }

    // Volume balok
    double getVolume() const {
        return length * width * height;
    }

    // Total panjang semua rusuk
    double getEdgeLength() const {
        return 4 * (length + width + height);
    }

    // Membuat balok baru hasil skala
    Cuboid scale(double factor) const {
        if (factor <= 0) throw invalid_argument("Skala harus > 0");
        return Cuboid(length * factor, width * factor, height * factor);
    }

    void print() const {
        cout << "Cuboid[length=" << length 
             << ", width=" << width 
             << ", height=" << height << "]" << endl;
    }
};

int main() {
    double l, w, h;
    cout << "Masukkan panjang: ";
    cin >> l;
    cout << "Masukkan lebar: ";
    cin >> w;
    cout << "Masukkan tinggi: ";
    cin >> h;

    try {
        Cuboid cuboid(l, w, h);

        cout << "Luas Permukaan = " << cuboid.getSurfaceArea() << endl;
        cout << "Volume = " << cuboid.getVolume() << endl;
        cout << "Keliling rusuk = " << cuboid.getEdgeLength() << endl;

        Cuboid scaled = cuboid.scale(2.0);
        cout << "Volume setelah diskala 2.0 = " << scaled.getVolume() << endl;
    } 
    catch (const exception& e) {
        cerr << "Error: " << e.what() << endl;
    }

    return 0;
}
