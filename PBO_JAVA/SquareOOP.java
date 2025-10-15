// File: SquareOOP.java
import java.util.Scanner;

public class SquareOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan sisi: ");
        double side = sc.nextDouble();

        // Gunakan kelas Square
        Square square = new Square(side);

        System.out.println("Luas = " + square.getArea());
        System.out.println("Keliling = " + square.getPerimeter());

        // Contoh method tambahan: scale
        Square scaled = square.scale(2.0);
        System.out.println("Luas setelah diskala 2.0 = " + scaled.getArea());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah bujur sangkar
class Square {
    private double side;

    // Konstruktor dengan validasi sederhana
    public Square(double side) {
        if (side < 0) {
            throw new IllegalArgumentException("Sisi harus >= 0");
        }
        this.side = side;
    }

    // Getter/Setter (enkapsulasi)
    public double getSide() { return side; }

    public void setSide(double side) {
        if (side < 0) throw new IllegalArgumentException("Sisi harus >= 0");
        this.side = side;
    }

    // Perilaku terkait Square
    public double getArea() {
        return side * side; // sisi²
    }

    public double getPerimeter() {
        return 4 * side; // 4 × sisi
    }

    // Contoh method yang mengembalikan objek baru (immutability style)
    public Square scale(double factor) {
        if (factor < 0) throw new IllegalArgumentException("Skala harus >= 0");
        return new Square(this.side * factor);
    }

    @Override
    public String toString() {
        return "Square[side=" + side + "]";
    }
}