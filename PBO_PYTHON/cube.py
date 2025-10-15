# File: cube_oop.py

class Cube:
    def __init__(self, side: float):
        if side < 0:
            raise ValueError("Sisi harus >= 0")
        self._side = side

    # Getter/Setter
    @property
    def side(self):
        return self._side

    @side.setter
    def side(self, value: float):
        if value < 0:
            raise ValueError("Sisi harus >= 0")
        self._side = value

    # Luas permukaan
    def get_surface_area(self):
        return 6 * self._side * self._side

    # Volume
    def get_volume(self):
        return self._side ** 3

    # Keliling semua rusuk
    def get_edge_length(self):
        return 12 * self._side

    # Membuat kubus baru hasil skala
    def scale(self, factor: float):
        if factor <= 0:
            raise ValueError("Skala harus > 0")
        return Cube(self._side * factor)

    def _str_(self):
        return f"Cube[side={self._side}]"


if __name__ == "__main__":
    s = float(input("Masukkan panjang sisi kubus: "))

    try:
        cube = Cube(s)
        print("Luas Permukaan =", cube.get_surface_area())
        print("Volume =", cube.get_volume())
        print("Keliling rusuk =", cube.get_edge_length())

        scaled = cube.scale(2.0)
        print("Volume setelah diskala 2.0 =", scaled.get_volume())
    except Exception as e:
        print("Error:", e)