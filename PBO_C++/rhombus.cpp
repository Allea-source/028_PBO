// File: BelahKetupatOOP.cpp
#include <iostream>
#include <stdexcept>
#include <cmath>
using namespace std;

class BelahKetupat {
private:
    double diagonal1;  // diagonal utama (d1)
    double diagonal2;  // diagonal kedua (d2)

public:
    // Konstruktor dengan validasi
    BelahKetupat(double d1, double d2) {
        if (d1 <= 0 || d2 <= 0) 
            throw invalid_argument("Diagonal harus lebih dari 0");
        diagonal1 = d1;
        diagonal2 = d2;
    }

    // Getter dan Setter
    double getDiagonal1() const { return diagonal1; }
    double getDiagonal2() const { return diagonal2; }

    void setDiagonal1(double d1) {
        if (d1 <= 0) throw invalid_argument("Diagonal harus lebih dari 0");
        diagonal1 = d1;
    }

    void setDiagonal2(double d2) {
        if (d2 <= 0) throw invalid_argument("Diagonal harus lebih dari 0");
        diagonal2 = d2;
    }

    // Hitung luas belah ketupat: (d1 * d2) / 2
    double getArea() const {
        return (diagonal1 * diagonal2) / 2.0;
    }

    // Hitung keliling belah ketupat
    // Keliling = 4 * sisi
    // Sisi dapat dihitung dari diagonal dengan rumus:
    // sisi = sqrt( (d1/2)^2 + (d2/2)^2 )
    double getPerimeter() const {
        double halfD1 = diagonal1 / 2.0;
        double halfD2 = diagonal2 / 2.0;
        double sisi = sqrt(halfD1 * halfD1 + halfD2 * halfD2);
        return 4 * sisi;
    }

    // Membuat belah ketupat baru hasil skala diagonal
    BelahKetupat scale(double factor) const {
        if (factor <= 0) throw invalid_argument("Skala harus > 0");
        return BelahKetupat(diagonal1 * factor, diagonal2 * factor);
    }

    void print() const {
        cout << "BelahKetupat[diagonal1=" << diagonal1 
             << ", diagonal2=" << diagonal2 << "]" << endl;
    }
};

int main() {
    double d1, d2;
    cout << "Masukkan diagonal 1: ";
    cin >> d1;
    cout << "Masukkan diagonal 2: ";
    cin >> d2;

    try {
        BelahKetupat bk(d1, d2);

        cout << "Luas = " << bk.getArea() << endl;
        cout << "Keliling = " << bk.getPerimeter() << endl;

        BelahKetupat scaled = bk.scale(2.0);
        cout << "Luas setelah diskala 2.0 = " << scaled.getArea() << endl;
        cout << "Keliling setelah diskala 2.0 = " << scaled.getPerimeter() << endl;
    }
    catch (const exception& e) {
        cerr << "Error: " << e.what() << endl;
    }

    return 0;
}

