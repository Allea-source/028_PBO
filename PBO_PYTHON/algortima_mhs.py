def main():
    try:
        n = int(input("Masukkan jumlah mahasiswa: "))
        if n <= 0:
            print("Jumlah mahasiswa harus lebih dari 0.")
            return
    except ValueError:
        print("Input harus berupa angka bulat.")
        return

    nilai = []
    nilai_tertinggi = 0
    nilai_terendah = 100
    jumlah_lulus = 0

    for i in range(n):
        while True:
            try:
                nilai_input = int(input(f"Masukkan nilai mahasiswa ke-{i+1} (0-100): "))
                if 0 <= nilai_input <= 100:
                    break
                else:
                    print("Nilai harus antara 0 sampai 100.")
            except ValueError:
                print("Input harus berupa angka.")
        
        nilai.append(nilai_input)

        if nilai_input > nilai_tertinggi:
            nilai_tertinggi = nilai_input
        if nilai_input < nilai_terendah:
            nilai_terendah = nilai_input
        if nilai_input >= 80:
            jumlah_lulus += 1

    print("\n=== Hasil Analisis Nilai ===")
    print(f"Nilai tertinggi : {nilai_tertinggi}")
    print(f"Nilai terendah  : {nilai_terendah}")
    print(f"Jumlah mahasiswa dengan nilai >= 80: {jumlah_lulus}")

if __name__ == "__main__":
    main()
