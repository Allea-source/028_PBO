// File: BelahKetupatOOP.java
import java.util.Scanner;

public class BelahKetupatOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan diagonal 1: ");
        double d1 = sc.nextDouble();

        System.out.print("Masukkan diagonal 2: ");
        double d2 = sc.nextDouble();

        // Gunakan kelas BelahKetupat
        BelahKetupat bk = new BelahKetupat(d1, d2);

        System.out.println("Luas = " + bk.getLuas());
        System.out.println("Keliling = " + bk.getKeliling());
        System.out.println("Panjang sisi = " + bk.getSisi());

        // Contoh method tambahan: scale (perkalian diagonal)
        BelahKetupat scaled = bk.scale(2.0);
        System.out.println("Luas setelah diskala 2.0 = " + scaled.getLuas());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah belah ketupat
class BelahKetupat {
    private double d1;
    private double d2;

    // Konstruktor dengan validasi sederhana
    public BelahKetupat(double d1, double d2) {
        if (d1 <= 0 || d2 <= 0) {
            throw new IllegalArgumentException("Diagonal harus > 0");
        }
        this.d1 = d1;
        this.d2 = d2;
    }

    // Getter dan Setter
    public double getD1() { return d1; }
    public double getD2() { return d2; }

    public void setD1(double d1) {
        if (d1 <= 0) throw new IllegalArgumentException("Diagonal harus > 0");
        this.d1 = d1;
    }

    public void setD2(double d2) {
        if (d2 <= 0) throw new IllegalArgumentException("Diagonal harus > 0");
        this.d2 = d2;
    }

    // Hitung panjang sisi berdasarkan diagonal
    public double getSisi() {
        return Math.sqrt(Math.pow(d1 / 2, 2) + Math.pow(d2 / 2, 2));
    }

    // Hitung luas belah ketupat
    public double getLuas() {
        return 0.5 * d1 * d2;
    }

    // Hitung keliling belah ketupat
    public double getKeliling() {
        return 4 * getSisi();
    }

    // Membuat belah ketupat baru hasil skala
    public BelahKetupat scale(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("Skala harus > 0");
        return new BelahKetupat(this.d1 * factor, this.d2 * factor);
    }

    @Override
    public String toString() {
        return "BelahKetupat[d1=" + d1 + ", d2=" + d2 + "]";
    }
}