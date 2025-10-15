// File: SphereOOP.java
import java.util.Scanner;

public class SphereOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jari-jari: ");
        double radius = sc.nextDouble();

        // Gunakan kelas Sphere
        Sphere sphere = new Sphere(radius);

        System.out.println("Luas Permukaan = " + sphere.getSurfaceArea());
        System.out.println("Volume = " + sphere.getVolume());

        // Contoh method tambahan: scale
        Sphere scaled = sphere.scale(2.0);
        System.out.println("Volume setelah diskala 2.0 = " + scaled.getVolume());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah bola
class Sphere {
    private double radius;

    // Konstruktor dengan validasi sederhana
    public Sphere(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Jari-jari harus >= 0");
        }
        this.radius = radius;
    }

    // Getter/Setter
    public double getRadius() { return radius; }

    public void setRadius(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Jari-jari harus >= 0");
        this.radius = radius;
    }

    // Luas permukaan bola
    public double getSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }

    // Volume bola
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    // Membuat bola baru hasil skala
    public Sphere scale(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("Skala harus > 0");
        return new Sphere(this.radius * factor);
    }

    @Override
    public String toString() {
        return "Sphere[radius=" + radius + "]";
    }
}