import math

class Rhombus:
    def __init__(self, d1, d2):
        if d1 < 0 or d2 < 0:
            raise ValueError("Kedua diagonal harus >= 0")
        self.d1 = d1
        self.d2 = d2

    # Getter & Setter dengan property
    @property
    def d1(self):
        return self._d1

    @d1.setter
    def d1(self, value):
        if value < 0:
            raise ValueError("Diagonal 1 harus >= 0")
        self._d1 = value

    @property
    def d2(self):
        return self._d2

    @d2.setter
    def d2(self, value):
        if value < 0:
            raise ValueError("Diagonal 2 harus >= 0")
        self._d2 = value

    # Hitung panjang sisi berdasarkan diagonal
    def get_side(self):
        return math.sqrt((self.d1 / 2) ** 2 + (self.d2 / 2) ** 2)

    # Luas belah ketupat
    def get_area(self):
        return 0.5 * self.d1 * self.d2

    # Keliling belah ketupat
    def get_perimeter(self):
        return 4 * self.get_side()

    # Membuat belah ketupat baru hasil skala
    def scale(self, factor):
        if factor < 0:
            raise ValueError("Skala harus >= 0")
        return Rhombus(self.d1 * factor, self.d2 * factor)

    def _str_(self):
        return f"Rhombus[d1={self.d1}, d2={self.d2}]"


if __name__ == "__main__":
    # Input pengguna
    d1 = float(input("Masukkan diagonal 1: ").replace(",", "."))
    d2 = float(input("Masukkan diagonal 2: ").replace(",", "."))

    rhombus = Rhombus(d1, d2)
    print("Luas =", rhombus.get_area())
    print("Keliling =", rhombus.get_perimeter())
    print("Sisi =", rhombus.get_side())

    # Contoh penggunaan metode scale
    scaled = rhombus.scale(2.0)
    print("Luas setelah diskala 2.0 =", scaled.get_area())
