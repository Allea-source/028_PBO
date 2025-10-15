// File: CubeOOP.java
import java.util.Scanner;

public class CubeOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi kubus: ");
        double side = sc.nextDouble();

        // Gunakan kelas Cube
        Cube cube = new Cube(side);

        System.out.println("Luas Permukaan = " + cube.getSurfaceArea());
        System.out.println("Volume = " + cube.getVolume());
        System.out.println("Keliling rusuk = " + cube.getEdgeLength());

        // Contoh method tambahan: scale
        Cube scaled = cube.scale(2.0);
        System.out.println("Volume setelah diskala 2.0 = " + scaled.getVolume());

        sc.close();
    }
}

// Kelas yang mengenkapsulasi data dan perilaku sebuah kubus
class Cube {
    private double side;

    // Konstruktor dengan validasi
    public Cube(double side) {
        if (side < 0) {
            throw new IllegalArgumentException("Sisi harus >= 0");
        }
        this.side = side;
    }

    // Getter/Setter
    public double getSide() { return side; }
    public void setSide(double side) {
        if (side < 0) throw new IllegalArgumentException("Sisi harus >= 0");
        this.side = side;
    }

    // Luas permukaan kubus
    public double getSurfaceArea() {
        return 6 * side * side;
    }

    // Volume kubus
    public double getVolume() {
        return side * side * side;
    }

    // Total panjang semua rusuk
    public double getEdgeLength() {
        return 12 * side;
    }

    // Membuat kubus baru hasil skala
    public Cube scale(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("Skala harus > 0");
        return new Cube(this.side * factor);
    }

    @Override
    public String toString() {
        return "Cube[side=" + side + "]";
    }
}