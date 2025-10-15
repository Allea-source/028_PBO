// File: CircleOOP.java
import java.util.Scanner;

public class CircleOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jari-jari: ");
        double radius = sc.nextDouble();

        // Gunakan kelas Circle
        Circle circle = new Circle(radius);

        System.out.println("Luas = " + circle.getArea());
        System.out.println("Keliling = " + circle.getCircumference());

        // Contoh method tambahan: scale
        Circle scaled = circle.scale(2.0);
        System.out.println("Luas setelah diskala 2.0 = " + scaled.getArea());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah lingkaran
class Circle {
    private double radius;

    // Konstruktor dengan validasi sederhana
    public Circle(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Jari-jari harus >= 0");
        }
        this.radius = radius;
    }

    // Getter/Setter (enkapsulasi)
    public double getRadius() { return radius; }

    public void setRadius(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Jari-jari harus >= 0");
        this.radius = radius;
    }

    // Perilaku terkait Circle
    public double getArea() {
        return Math.PI * radius * radius; // πr²
    }

    public double getCircumference() {
        return 2 * Math.PI * radius; // 2πr
    }

    // Contoh method yang mengembalikan objek baru (immutability style)
    public Circle scale(double factor) {
        if (factor < 0) throw new IllegalArgumentException("Skala harus >= 0");
        return new Circle(this.radius * factor);
    }

    @Override
    public String toString() {
        return "Circle[radius=" + radius + "]";
    }
}