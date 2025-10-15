class Square:
    def __init__(self, side):
        if side < 0:
            raise ValueError("Sisi harus >= 0")
        self.side = side

    # Getter & Setter dengan property
    @property
    def side(self):
        return self._side

    @side.setter
    def side(self, value):
        if value < 0:
            raise ValueError("Sisi harus >= 0")
        self._side = value

    # Luas bujur sangkar
    def get_area(self):
        return self.side * self.side

    # Keliling bujur sangkar
    def get_perimeter(self):
        return 4 * self.side

    # Membuat bujur sangkar baru hasil skala
    def scale(self, factor):
        if factor < 0:
            raise ValueError("Skala harus >= 0")
        return Square(self.side * factor)

    def _str_(self):
        return f"Square[side={self.side}]"


if __name__ == "__main__":
    side = float(input("Masukkan sisi: "))

    square = Square(side)
    print("Luas =", square.get_area())
    print("Keliling =", square.get_perimeter())

    scaled = square.scale(2.0)
    print("Luas setelah diskala 2.0 =", scaled.get_area())