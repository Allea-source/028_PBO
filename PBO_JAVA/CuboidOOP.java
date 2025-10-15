// File: CuboidOOP.java
import java.util.Scanner;

public class CuboidOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        double length = sc.nextDouble();

        System.out.print("Masukkan lebar: ");
        double width = sc.nextDouble();

        System.out.print("Masukkan tinggi: ");
        double height = sc.nextDouble();

        // Gunakan kelas Cuboid
        Cuboid cuboid = new Cuboid(length, width, height);

        System.out.println("Luas Permukaan = " + cuboid.getSurfaceArea());
        System.out.println("Volume = " + cuboid.getVolume());
        System.out.println("Keliling rusuk = " + cuboid.getEdgeLength());

        // Contoh method tambahan: scale
        Cuboid scaled = cuboid.scale(2.0);
        System.out.println("Volume setelah diskala 2.0 = " + scaled.getVolume());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah balok
class Cuboid {
    private double length;
    private double width;
    private double height;

    // Konstruktor dengan validasi sederhana
    public Cuboid(double length, double width, double height) {
        if (length < 0 || width < 0 || height < 0) {
            throw new IllegalArgumentException("Panjang, lebar, dan tinggi harus >= 0");
        }
        this.length = length;
        this.width = width;
        this.height = height;
    }

    // Getter/Setter
    public double getLength() { return length; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }

    public void setLength(double length) {
        if (length < 0) throw new IllegalArgumentException("Panjang harus >= 0");
        this.length = length;
    }

    public void setWidth(double width) {
        if (width < 0) throw new IllegalArgumentException("Lebar harus >= 0");
        this.width = width;
    }

    public void setHeight(double height) {
        if (height < 0) throw new IllegalArgumentException("Tinggi harus >= 0");
        this.height = height;
    }

    // Luas permukaan balok
    public double getSurfaceArea() {
        return 2 * (length * width + length * height + width * height);
    }

    // Volume balok
    public double getVolume() {
        return length * width * height;
    }

    // Total panjang semua rusuk
    public double getEdgeLength() {
        return 4 * (length + width + height);
    }

    // Membuat balok baru hasil skala
    public Cuboid scale(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("Skala harus > 0");
        return new Cuboid(this.length * factor, this.width * factor, this.height * factor);
    }

    @Override
    public String toString() {
        return "Cuboid[length=" + length + ", width=" + width + ", height=" + height + "]";
    }
}