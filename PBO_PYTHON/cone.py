# File: cone_oop.py
import math

class Cone:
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

    # Garis pelukis
    def get_slant_height(self):
        return math.sqrt(self._radius ** 2 + self._height ** 2)

    # Luas permukaan kerucut
    def get_surface_area(self):
        return math.pi * self._radius ** 2 + math.pi * self._radius * self.get_slant_height()

    # Volume kerucut
    def get_volume(self):
        return (1.0 / 3.0) * math.pi * self._radius ** 2 * self._height

    # Membuat kerucut baru hasil skala
    def scale(self, factor: float):
        if factor <= 0:
            raise ValueError("Skala harus > 0")
        return Cone(self._radius * factor, self._height * factor)

    def _str_(self):
        return f"Cone[radius={self._radius}, height={self._height}]"


if __name__ == "__main__":
    r = float(input("Masukkan jari-jari: "))
    h = float(input("Masukkan tinggi: "))

    try:
        cone = Cone(r, h)
        print("Luas Permukaan =", cone.get_surface_area())
        print("Volume =", cone.get_volume())
        print("Garis Pelukis =", cone.get_slant_height())

        scaled = cone.scale(2.0)
        print("Volume setelah diskala 2.0 =", scaled.get_volume())
    except Exception as e:
        print("Error:", e)