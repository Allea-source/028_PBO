// File: ConeOOP.java
import java.util.Scanner;

public class ConeOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jari-jari: ");
        double radius = sc.nextDouble();

        System.out.print("Masukkan tinggi: ");
        double height = sc.nextDouble();

        // Gunakan kelas Cone
        Cone cone = new Cone(radius, height);

        System.out.println("Luas Permukaan = " + cone.getSurfaceArea());
        System.out.println("Volume = " + cone.getVolume());
        System.out.println("Garis Pelukis = " + cone.getSlantHeight());

        // Contoh method tambahan: scale
        Cone scaled = cone.scale(2.0);
        System.out.println("Volume setelah diskala 2.0 = " + scaled.getVolume());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah kerucut
class Cone {
    private double radius;
    private double height;

    // Konstruktor dengan validasi sederhana
    public Cone(double radius, double height) {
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

    // Garis pelukis
    public double getSlantHeight() {
        return Math.sqrt(radius * radius + height * height);
    }

    // Luas permukaan kerucut
    public double getSurfaceArea() {
        return Math.PI * radius * radius + Math.PI * radius * getSlantHeight();
    }

    // Volume kerucut
    public double getVolume() {
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }

    // Membuat kerucut baru hasil skala
    public Cone scale(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("Skala harus > 0");
        return new Cone(this.radius * factor, this.height * factor);
    }

    @Override
    public String toString() {
        return "Cone[radius=" + radius + ", height=" + height + "]";
    }
}