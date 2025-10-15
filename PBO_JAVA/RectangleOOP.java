// File: RectangleOOP.java
import java.util.Scanner;

public class RectangleOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        double length = sc.nextDouble();

        System.out.print("Masukkan lebar: ");
        double width = sc.nextDouble();

        // Gunakan kelas Rectangle
        Rectangle rect = new Rectangle(length, width);

        System.out.println("Luas = " + rect.getArea());
        System.out.println("Keliling = " + rect.getPerimeter());

        // Contoh method tambahan: scale
        Rectangle scaled = rect.scale(2.0);
        System.out.println("Luas setelah diskala 2.0 = " + scaled.getArea());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah persegi panjang
class Rectangle {
    private double length;
    private double width;

    // Konstruktor dengan validasi sederhana
    public Rectangle(double length, double width) {
        if (length < 0 || width < 0) {
            throw new IllegalArgumentException("Panjang dan lebar harus >= 0");
        }
        this.length = length;
        this.width = width;
    }

    // Getter/Setter (enkapsulasi)
    public double getLength() { return length; }
    public double getWidth() { return width; }

    public void setLength(double length) {
        if (length < 0) throw new IllegalArgumentException("Panjang harus >= 0");
        this.length = length;
    }

    public void setWidth(double width) {
        if (width < 0) throw new IllegalArgumentException("Lebar harus >= 0");
        this.width = width;
    }

    // Perilaku terkait Rectangle
    public double getArea() {
        return length * width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    // Contoh method yang mengembalikan objek baru (immutability style)
    public Rectangle scale(double factor) {
        if (factor < 0) throw new IllegalArgumentException("Skala harus >= 0");
        return new Rectangle(this.length * factor, this.width * factor);
    }

    @Override
    public String toString() {
        return "Rectangle[length=" + length + ", width=" + width + "]";
    }
}