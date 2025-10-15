#include <iostream>
#include <stdexcept>
using namespace std;

class Square {
private:
    double side;

public:
    // Konstruktor dengan validasi
    Square(double side) {
        if (side < 0) {
            throw invalid_argument("Sisi harus >= 0");
        }
        this->side = side;
    }

    // Getter & Setter
    double getSide() const { return side; }

    void setSide(double s) {
        if (s < 0) throw invalid_argument("Sisi harus >= 0");
        side = s;
    }

    // Luas bujur sangkar
    double getArea() const {
        return side * side;
    }

    // Keliling bujur sangkar
    double getPerimeter() const {
        return 4 * side;
    }

    // Membuat bujur sangkar baru hasil skala
    Square scale(double factor) const {
        if (factor < 0) throw invalid_argument("Skala harus >= 0");
        return Square(side * factor);
    }
};

int main() {
    double side;
    cout << "Masukkan sisi: ";
    cin >> side;

    Square square(side);

    cout << "Luas = " << square.getArea() << endl;
    cout << "Keliling = " << square.getPerimeter() << endl;

    Square scaled = square.scale(2.0);
    cout << "Luas setelah diskala 2.0 = " << scaled.getArea() << endl;

    return 0;
}
