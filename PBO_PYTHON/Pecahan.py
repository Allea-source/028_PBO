from math import gcd

class Pecahan:
    def __init__(self, pembilang, penyebut):
        self.set_pembilang(pembilang)
        self.set_penyebut(penyebut)

    # Setter dan Getter pembilang
    def set_pembilang(self, pembilang):
        self._pembilang = pembilang

    def get_pembilang(self):
        return self._pembilang

    # Setter dan Getter penyebut
    def set_penyebut(self, penyebut):
        if penyebut == 0:
            raise ValueError("Penyebut tidak boleh nol")
        self._penyebut = penyebut

    def get_penyebut(self):
        return self._penyebut

    # Menyederhanakan pecahan
    def simplify_pecah(self):
        pembilang = self._pembilang
        penyebut = self._penyebut
        pembagi = gcd(pembilang, penyebut)
        pembilang //= pembagi
        penyebut //= pembagi

        # Normalisasi tanda
        if penyebut < 0:
            pembilang = -pembilang
            penyebut = -penyebut

        return Pecahan(pembilang, penyebut)

    # Penjumlahan
    def jumlah_pecah(self, other):
        pembilang_baru = self._pembilang * other.get_penyebut() + other.get_pembilang() * self._penyebut
        penyebut_baru = self._penyebut * other.get_penyebut()
        return Pecahan(pembilang_baru, penyebut_baru).simplify_pecah()

    # Pengurangan
    def mines_pecah(self, other):
        pembilang_baru = self._pembilang * other.get_penyebut() - other.get_pembilang() * self._penyebut
        penyebut_baru = self._penyebut * other.get_penyebut()
        return Pecahan(pembilang_baru, penyebut_baru).simplify_pecah()

    # Perkalian
    def kali_pecah(self, other):
        pembilang_baru = self._pembilang * other.get_pembilang()
        penyebut_baru = self._penyebut * other.get_penyebut()
        return Pecahan(pembilang_baru, penyebut_baru).simplify_pecah()

    # Pembagian
    def bagi_pecah(self, other):
        if other.get_pembilang() == 0:
            raise ZeroDivisionError("Tidak bisa membagi dengan pecahan nol")
        pembilang_baru = self._pembilang * other.get_penyebut()
        penyebut_baru = self._penyebut * other.get_pembilang()
        return Pecahan(pembilang_baru, penyebut_baru).simplify_pecah()

    def __str__(self):
        return f"{self._pembilang}/{self._penyebut}"

# Fungsi bantu untuk input dari user
def input_pecahan(nomor):
    while True:
        try:
            print(f"\nMasukkan pecahan ke-{nomor}:")
            pembilang = int(input("  Pembilang: "))
            penyebut = int(input("  Penyebut: "))
            return Pecahan(pembilang, penyebut)
        except ValueError:
            print("Input harus berupa angka bulat dan penyebut tidak boleh nol.")
        except ZeroDivisionError:
            print("Penyebut tidak boleh nol!")

# Main program
if __name__ == "__main__":
    print("=== Operasi Pecahan ===")
    pecah1 = input_pecahan(1)
    pecah2 = input_pecahan(2)

    print("\nHasil Operasi:")
    print("Pecahan 1:", pecah1)
    print("Pecahan 2:", pecah2)
    print("Penjumlahan :", pecah1.jumlah_pecah(pecah2))
    print("Pengurangan :", pecah1.mines_pecah(pecah2))
    print("Perkalian   :", pecah1.kali_pecah(pecah2))
    print("Pembagian   :", pecah1.bagi_pecah(pecah2))
