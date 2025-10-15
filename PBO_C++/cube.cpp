// File: CubeOOP.cpp
#include <iostream>
#include <stdexcept>
using namespace std;

class Cube {
private:
    double side;

public:
    // Konstruktor dengan validasi
    Cube(double side) {
        if (side < 0) throw invalid_argument("Sisi harus >= 0");
        this->side = side;
    }

    // Getter/Setter
    double getSide() const { return side; }
    void setSide(double s) {
        if (s < 0) throw invalid_argument("Sisi harus >= 0");
        side = s;
    }

    // Luas permukaan
    double getSurfaceArea() const {
        return 6 * side * side;
    }

    // Volume
    double getVolume() const {
        return side * side * side;
    }

    // Keliling semua rusuk
    double getEdgeLength() const {
        return 12 * side;
    }

    // Membuat kubus baru hasil skala
    Cube scale(double factor) const {
        if (factor <= 0) throw invalid_argument("Skala harus > 0");
        return Cube(side * factor);
    }

    void print() const {
        cout << "Cube[side=" << side << "]" << endl;
    }
};

int main() {
    double s;
    cout << "Masukkan panjang sisi kubus: ";
    cin >> s;

    try {
        Cube cube(s);

        cout << "Luas Permukaan = " << cube.getSurfaceArea() << endl;
        cout << "Volume = " << cube.getVolume() << endl;
        cout << "Keliling rusuk = " << cube.getEdgeLength() << endl;

        Cube scaled = cube.scale(2.0);
        cout << "Volume setelah diskala 2.0 = " << scaled.getVolume() << endl;
    } 
    catch (const exception& e) {
        cerr << "Error: " << e.what() << endl;
    }

    return 0;
}
