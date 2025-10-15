import math

class Circle:
    def __init__(self, radius):
        if radius < 0:
            raise ValueError("Jari-jari harus >= 0")
        self.radius = radius

    # Getter & Setter dengan property
    @property
    def radius(self):
        return self._radius

    @radius.setter
    def radius(self, value):
        if value < 0:
            raise ValueError("Jari-jari harus >= 0")
        self._radius = value

    # Luas lingkaran
    def get_area(self):
        return math.pi * self.radius * self.radius

    # Keliling lingkaran
    def get_circumference(self):
        return 2 * math.pi * self.radius

    # Membuat lingkaran baru hasil skala
    def scale(self, factor):
        if factor < 0:
            raise ValueError("Skala harus >= 0")
        return Circle(self.radius * factor)

    def _str_(self):
        return f"Circle[radius={self.radius}]"


if __name__ == "__main__":
    radius = float(input("Masukkan jari-jari: "))

    circle = Circle(radius)
    print("Luas =", circle.get_area())
    print("Keliling =", circle.get_circumference())

    scaled = circle.scale(2.0)
    print("Luas setelah diskala 2.0 =", scaled.get_area())