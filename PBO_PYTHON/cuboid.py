# File: cuboid_oop.py

class Cuboid:
    def __init__(self, length: float, width: float, height: float):
        if length < 0 or width < 0 or height < 0:
            raise ValueError("Panjang, lebar, dan tinggi harus >= 0")
        self._length = length
        self._width = width
        self._height = height

    # Getter/Setter
    @property
    def length(self):
        return self._length

    @length.setter
    def length(self, value: float):
        if value < 0:
            raise ValueError("Panjang harus >= 0")
        self._length = value

    @property
    def width(self):
        return self._width

    @width.setter
    def width(self, value: float):
        if value < 0:
            raise ValueError("Lebar harus >= 0")
        self._width = value

    @property
    def height(self):
        return self._height

    @height.setter
    def height(self, value: float):
        if value < 0:
            raise ValueError("Tinggi harus >= 0")
        self._height = value

    # Luas permukaan
    def get_surface_area(self):
        return 2 * (self._length * self._width + self._length * self._height + self._width * self._height)

    # Volume
    def get_volume(self):
        return self._length * self._width * self._height

    # Keliling semua rusuk
    def get_edge_length(self):
        return 4 * (self._length + self._width + self._height)

    # Membuat balok baru hasil skala
    def scale(self, factor: float):
        if factor <= 0:
            raise ValueError("Skala harus > 0")
        return Cuboid(self._length * factor, self._width * factor, self._height * factor)

    def _str_(self):
        return f"Cuboid[length={self._length}, width={self._width}, height={self._height}]"


if __name__ == "__main__":
    l = float(input("Masukkan panjang: "))
    w = float(input("Masukkan lebar: "))
    h = float(input("Masukkan tinggi: "))

    try:
        cuboid = Cuboid(l, w, h)
        print("Luas Permukaan =", cuboid.get_surface_area())
        print("Volume =", cuboid.get_volume())
        print("Keliling rusuk =", cuboid.get_edge_length())

        scaled = cuboid.scale(2.0)
        print("Volume setelah diskala 2.0 =", scaled.get_volume())
    except Exception as e:
        print("Error:", e)