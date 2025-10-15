import java.util.Scanner;

class Pecahan {
    private int pembilang;
    private int penyebut;

    public Pecahan(int pembilang, int penyebut) {
        setPembilang(pembilang);
        setPenyebut(penyebut);
    }

    public void setPembilang(int pembilang) {
        this.pembilang = pembilang;
    }

    public int getPembilang() {
        return pembilang;
    }

    public void setPenyebut(int penyebut) {
        if (penyebut == 0) {
            throw new IllegalArgumentException("Penyebut tidak boleh nol");
        }
        this.penyebut = penyebut;
    }

    public int getPenyebut() {
        return penyebut;
    }

    // Sederhanakan pecahan
    public Pecahan simplifyPecah() {
        int gcd = gcd(pembilang, penyebut);
        int newPembilang = pembilang / gcd;
        int newPenyebut = penyebut / gcd;

        // Normalisasi tanda
        if (newPenyebut < 0) {
            newPenyebut *= -1;
            newPembilang *= -1;
        }

        return new Pecahan(newPembilang, newPenyebut);
    }

    // Penjumlahan
    public Pecahan jumlahPecah(Pecahan p) {
        int pemb = this.pembilang * p.getPenyebut() + p.getPembilang() * this.penyebut;
        int peny = this.penyebut * p.getPenyebut();
        return new Pecahan(pemb, peny).simplifyPecah();
    }

    // Pengurangan
    public Pecahan minesPecah(Pecahan p) {
        int pemb = this.pembilang * p.getPenyebut() - p.getPembilang() * this.penyebut;
        int peny = this.penyebut * p.getPenyebut();
        return new Pecahan(pemb, peny).simplifyPecah();
    }

    // Perkalian
    public Pecahan kaliPecah(Pecahan p) {
        int pemb = this.pembilang * p.getPembilang();
        int peny = this.penyebut * p.getPenyebut();
        return new Pecahan(pemb, peny).simplifyPecah();
    }

    // Pembagian
    public Pecahan bagiPecah(Pecahan p) {
        if (p.getPembilang() == 0) {
            throw new ArithmeticException("Tidak bisa membagi dengan pecahan nol");
        }
        int pemb = this.pembilang * p.getPenyebut();
        int peny = this.penyebut * p.getPembilang();
        return new Pecahan(pemb, peny).simplifyPecah();
    }

    // GCD
    private int gcd(int a, int b) {
        if (b == 0) return Math.abs(a);
        return gcd(b, a % b);
    }

    public String toString() {
        return pembilang + "/" + penyebut;
    }

    // Main program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Masukkan pecahan pertama:");
        System.out.print("  Pembilang: ");
        int p1 = scanner.nextInt();
        System.out.print("  Penyebut : ");
        int q1 = scanner.nextInt();

        System.out.println("Masukkan pecahan kedua:");
        System.out.print("  Pembilang: ");
        int p2 = scanner.nextInt();
        System.out.print("  Penyebut : ");
        int q2 = scanner.nextInt();

        Pecahan pecah1 = new Pecahan(p1, q1);
        Pecahan pecah2 = new Pecahan(p2, q2);

        System.out.println("\nHasil Operasi:");
        System.out.println("Penjumlahan: " + pecah1.jumlahPecah(pecah2));
        System.out.println("Pengurangan: " + pecah1.minesPecah(pecah2));
        System.out.println("Perkalian  : " + pecah1.kaliPecah(pecah2));
        System.out.println("Pembagian  : " + pecah1.bagiPecah(pecah2));
    }
}
