public class pengunjungCafe17 {

    // Langkah 2 + soal 2a (pakai for-each)
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // Soal 3: versi dengan nomor meja (varargs di paling akhir)
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // Soal 4
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        // Langkah 3 dan 5
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        // Soal 1: tanpa argumen
        daftarPengunjung();

        // Soal 2b: kirim array langsung
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);

        // Soal 3: dengan nomor meja
        daftarPengunjung(5, "Ali", "Budi", "Citra");
        daftarPengunjung(2, tamu);

        // Soal 4
        System.out.println("1 argumen : " + hitungTotalBelanja(15000));
        System.out.println("3 argumen : " + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("5 argumen : " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}