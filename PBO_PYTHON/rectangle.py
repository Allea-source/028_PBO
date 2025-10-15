class Rectangle:
    def __init__(self, length, width):
        if length < 0 or width < 0:
            raise ValueError("Panjang dan lebar harus >= 0")
        self.length = length
        self.width = width

    # Getter & Setter dengan property
    @property
    def length(self):
        return self._length

    @length.setter
    def length(self, value):
        if value < 0:
            raise ValueError("Panjang harus >= 0")
        self._length = value

    @property
    def width(self):
        return self._width

    @width.setter
    def width(self, value):
        if value < 0:
            raise ValueError("Lebar harus >= 0")
        self._width = value

    # Metode luas
    def get_area(self):
        return self.length * self.width

    # Metode keliling
    def get_perimeter(self):
        return 2 * (self.length + self.width)

    # Membuat rectangle baru dengan skala
    def scale(self, factor):
        if factor < 0:
            raise ValueError("Skala harus >= 0")
        return Rectangle(self.length * factor, self.width * factor)

    def _str_(self):
        return f"Rectangle[length={self.length}, width={self.width}]"


if __name__ == "__main__":
    length = float(input("Masukkan panjang: "))
    width = float(input("Masukkan lebar: "))

    rect = Rectangle(length, width)
    print("Luas =", rect.get_area())
    print("Keliling =", rect.get_perimeter())

    scaled = rect.scale(2.0)
    print("Luas setelah diskala 2.0 =", scaled.get_area())