# File: cylinder_oop.py
import math

class Cylinder:
    def __init__(self, radius: float, height: float):
        if radius < 0 or height < 0:
            raise ValueError("Jari-jari dan tinggi harus >= 0")
        self._radius = radius
        self._height = height

    # Getter/Setter
    @property
    def radius(self):
        return self._radius

    @radius.setter
    def radius(self, value: float):
        if value < 0:
            raise ValueError("Jari-jari harus >= 0")
        self._radius = value

    @property
    def height(self):
        return self._height

    @height.setter
    def height(self, value: float):
        if value < 0:
            raise ValueError("Tinggi harus >= 0")
        self._height = value

    # Luas permukaan silinder
    def get_surface_area(self):
        return 2 * math.pi * self._radius * (self._radius + self._height)

    # Volume silinder
    def get_volume(self):
        return math.pi * self._radius ** 2 * self._height

    # Membuat silinder baru hasil skala
    def scale(self, factor: float):
        if factor <= 0:
            raise ValueError("Skala harus > 0")
        return Cylinder(self._radius * factor, self._height * factor)

    def _str_(self):
        return f"Cylinder[radius={self._radius}, height={self._height}]"


if __name__ == "__main__":
    r = float(input("Masukkan jari-jari: "))
    h = float(input("Masukkan tinggi: "))

    try:
        cylinder = Cylinder(r, h)
        print("Luas Permukaan =", cylinder.get_surface_area())
        print("Volume =", cylinder.get_volume())

        scaled = cylinder.scale(2.0)
        print("Volume setelah diskala 2.0 =", scaled.get_volume())
    except Exception as e:
        print("Error:", e)