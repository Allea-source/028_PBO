// File: TriangleOOP.java
import java.util.Scanner;

public class TriangleOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan sisi a: ");
        double a = sc.nextDouble();

        System.out.print("Masukkan sisi b: ");
        double b = sc.nextDouble();

        System.out.print("Masukkan sisi c: ");
        double c = sc.nextDouble();

        // Gunakan kelas Triangle
        Triangle triangle = new Triangle(a, b, c);

        System.out.println("Luas = " + triangle.getArea());
        System.out.println("Keliling = " + triangle.getPerimeter());

        // Contoh method tambahan: scale
        Triangle scaled = triangle.scale(2.0);
        System.out.println("Luas setelah diskala 2.0 = " + scaled.getArea());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah segitiga
class Triangle {
    private double a, b, c; // sisi segitiga

    // Konstruktor dengan validasi sederhana
    public Triangle(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Sisi harus > 0");
        }
        // Validasi segitiga: jumlah 2 sisi harus lebih besar dari sisi ketiga
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Sisi tidak membentuk segitiga valid");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Getter
    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }

    // Setter
    public void setA(double a) {
        if (a <= 0) throw new IllegalArgumentException("Sisi harus > 0");
        this.a = a;
    }
    public void setB(double b) {
        if (b <= 0) throw new IllegalArgumentException("Sisi harus > 0");
        this.b = b;
    }
    public void setC(double c) {
        if (c <= 0) throw new IllegalArgumentException("Sisi harus > 0");
        this.c = c;
    }

    // Luas dengan rumus Heron
    public double getArea() {
        double s = getPerimeter() / 2.0; // setengah keliling
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    // Keliling segitiga
    public double getPerimeter() {
        return a + b + c;
    }

    // Contoh method yang mengembalikan objek baru (immutability style)
    public Triangle scale(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("Skala harus > 0");
        return new Triangle(this.a * factor, this.b * factor, this.c * factor);
    }

    @Override
    public String toString() {
        return "Triangle[a=" + a + ", b=" + b + ", c=" + c + "]";
    }
}