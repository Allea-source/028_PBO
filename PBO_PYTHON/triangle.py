# File: triangle_oop.py
import math

class Triangle:
    def __init__(self, a, b, c):
        if a <= 0 or b <= 0 or c <= 0:
            raise ValueError("Sisi harus > 0")
        if a + b <= c or a + c <= b or b + c <= a:
            raise ValueError("Sisi tidak membentuk segitiga valid")
        self._a = a
        self._b = b
        self._c = c

    # Getter
    @property
    def a(self): return self._a
    @property
    def b(self): return self._b
    @property
    def c(self): return self._c

    # Setter
    @a.setter
    def a(self, value):
        if value <= 0: raise ValueError("Sisi harus > 0")
        self._a = value

    @b.setter
    def b(self, value):
        if value <= 0: raise ValueError("Sisi harus > 0")
        self._b = value

    @c.setter
    def c(self, value):
        if value <= 0: raise ValueError("Sisi harus > 0")
        self._c = value

    # Keliling
    def get_perimeter(self):
        return self._a + self._b + self._c

    # Luas (Heron)
    def get_area(self):
        s = self.get_perimeter() / 2.0
        return math.sqrt(s * (s - self._a) * (s - self._b) * (s - self._c))

    # Scale (return objek baru)
    def scale(self, factor):
        if factor <= 0:
            raise ValueError("Skala harus > 0")
        return Triangle(self._a * factor, self._b * factor, self._c * factor)

    def _str_(self):
        return f"Triangle[a={self._a}, b={self._b}, c={self._c}]"


if __name__ == "__main__":
    a = float(input("Masukkan sisi a: "))
    b = float(input("Masukkan sisi b: "))
    c = float(input("Masukkan sisi c: "))

    try:
        t = Triangle(a, b, c)

        print("Luas =", t.get_area())
        print("Keliling =", t.get_perimeter())

        scaled = t.scale(2.0)
        print("Luas setelah diskala 2.0 =", scaled.get_area())

    except Exception as e:
        print("Error:", e)