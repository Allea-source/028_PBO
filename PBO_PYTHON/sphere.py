# File: sphere_oop.py
import math

class Sphere:
    def __init__(self, radius: float):
        if radius < 0:
            raise ValueError("Jari-jari harus >= 0")
        self._radius = radius

    # Getter/Setter
    @property
    def radius(self):
        return self._radius

    @radius.setter
    def radius(self, value: float):
        if value < 0:
            raise ValueError("Jari-jari harus >= 0")
        self._radius = value

    # Luas permukaan bola
    def get_surface_area(self):
        return 4 * math.pi * self._radius ** 2

    # Volume bola
    def get_volume(self):
        return (4.0 / 3.0) * math.pi * self._radius ** 3

    # Membuat bola baru hasil skala
    def scale(self, factor: float):
        if factor <= 0:
            raise ValueError("Skala harus > 0")
        return Sphere(self._radius * factor)

    def _str_(self):
        return f"Sphere[radius={self._radius}]"


if __name__ == "__main__":
    r = float(input("Masukkan jari-jari: "))

    try:
        sphere = Sphere(r)
        print("Luas Permukaan =", sphere.get_surface_area())
        print("Volume =", sphere.get_volume())

        scaled = sphere.scale(2.0)
        print("Volume setelah diskala 2.0 =", scaled.get_volume())
    except Exception as e:
        print("Error:", e)