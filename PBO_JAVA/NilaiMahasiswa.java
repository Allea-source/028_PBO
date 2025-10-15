import java.util.Scanner;

public class NilaiMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah mahasiswa harus lebih dari 0.");
            return;
        }

        int[] nilai = new int[n];
        int nilaiTertinggi = 0;
        int nilaiTerendah = 100;
        int jumlahLulus = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + " (0-100): ");
            int nilaiInput = input.nextInt();

            while (nilaiInput < 0 || nilaiInput > 100) {
                System.out.print("Nilai tidak valid. Ulangi (0-100): ");
                nilaiInput = input.nextInt();
            }

            nilai[i] = nilaiInput;

            if (nilaiInput > nilaiTertinggi) nilaiTertinggi = nilaiInput;
            if (nilaiInput < nilaiTerendah) nilaiTerendah = nilaiInput;
            if (nilaiInput >= 80) jumlahLulus++;
        }

        System.out.println("\n=== Hasil Analisis Nilai ===");
        System.out.println("Nilai tertinggi : " + nilaiTertinggi);
        System.out.println("Nilai terendah  : " + nilaiTerendah);
        System.out.println("Jumlah mahasiswa dengan nilai >= 80: " + jumlahLulus);
    }
}
