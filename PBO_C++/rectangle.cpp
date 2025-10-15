#include <iostream>
#include <stdexcept>
using namespace std;

class Rectangle {
private:
    double length;
    double width;

public:
    // Konstruktor dengan validasi
    Rectangle(double length, double width) {
        if (length < 0 || width < 0) {
            throw invalid_argument("Panjang dan lebar harus >= 0");
        }
        this->length = length;
        this->width = width;
    }

    // Getter
    double getLength() const { return length; }
    double getWidth() const { return width; }

    // Setter
    void setLength(double length) {
        if (length < 0) throw invalid_argument("Panjang harus >= 0");
        this->length = length;
    }

    void setWidth(double width) {
        if (width < 0) throw invalid_argument("Lebar harus >= 0");
        this->width = width;
    }

    // Metode luas
    double getArea() const {
        return length * width;
    }

    // Metode keliling
    double getPerimeter() const {
        return 2 * (length + width);
    }

    // Membuat persegi panjang baru dengan skala
    Rectangle scale(double factor) const {
        if (factor < 0) throw invalid_argument("Skala harus >= 0");
        return Rectangle(length * factor, width * factor);
    }
};

int main() {
    double length, width;
    cout << "Masukkan panjang: ";
    cin >> length;
    cout << "Masukkan lebar: ";
    cin >> width;

    Rectangle rect(length, width);

    cout << "Luas = " << rect.getArea() << endl;
    cout << "Keliling = " << rect.getPerimeter() << endl;

    Rectangle scaled = rect.scale(2.0);
    cout << "Luas setelah diskala 2.0 = " << scaled.getArea() << endl;

    return 0;
}
