// File: CylinderOOP.java
import java.util.Scanner;

public class CylinderOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jari-jari: ");
        double radius = sc.nextDouble();

        System.out.print("Masukkan tinggi: ");
        double height = sc.nextDouble();

        // Gunakan kelas Cylinder
        Cylinder cylinder = new Cylinder(radius, height);

        System.out.println("Luas Permukaan = " + cylinder.getSurfaceArea());
        System.out.println("Volume = " + cylinder.getVolume());

        // Contoh method tambahan: scale
        Cylinder scaled = cylinder.scale(2.0);
        System.out.println("Volume setelah diskala 2.0 = " + scaled.getVolume());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah silinder
class Cylinder {
    private double radius;
    private double height;

    // Konstruktor dengan validasi sederhana
    public Cylinder(double radius, double height) {
        if (radius < 0 || height < 0) {
            throw new IllegalArgumentException("Jari-jari dan tinggi harus >= 0");
        }
        this.radius = radius;
        this.height = height;
    }

    // Getter/Setter
    public double getRadius() { return radius; }
    public double getHeight() { return height; }

    public void setRadius(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Jari-jari harus >= 0");
        this.radius = radius;
    }

    public void setHeight(double height) {
        if (height < 0) throw new IllegalArgumentException("Tinggi harus >= 0");
        this.height = height;
    }

    // Luas permukaan silinder
    public double getSurfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    // Volume silinder
    public double getVolume() {
        return Math.PI * radius * radius * height;
    }

    // Membuat silinder baru hasil skala
    public Cylinder scale(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("Skala harus > 0");
        return new Cylinder(this.radius * factor, this.height * factor);
    }

    @Override
    public String toString() {
        return "Cylinder[radius=" + radius + ", height=" + height + "]";
    }
}