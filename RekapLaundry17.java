import java.util.Scanner;

public class RekapLaundry17 {
    static void inputBeratCucian(Scanner sc, int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nInput berat cucian (kg) - " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, String[] hari) {
        System.out.println("\n=== TABEL REKAP CUCIAN ===");
        System.out.printf("%-16s %-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-11s", h);
        }
        System.out.println("Total (kg)");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-16s Rp%-8d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-11d", data[i][j]);
            }
            System.out.println(totalPerLayanan(data, i));
        }
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int tot = totalPerLayanan(data, i);
            if (tot > maxBerat) {
                maxBerat = tot;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan tertinggi: " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariMax = 0;
        int maxHarian = 0;

        for (int i = 0; i < data.length; i++) {
            maxHarian += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxHarian) {
                maxHarian = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        long totalPendapatan = 0;
        System.out.println("\n=== PENDAPATAN ===");
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + ": Rp" + pendapatan);
        }
        System.out.println("Total Pendapatan Keseluruhan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine(); // membersihkan newline setelah nextInt()

        String[] layanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();

            System.out.print("Harga/kg " + layanan[i] + ": ");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine(); // membersihkan newline sebelum membaca nama layanan berikutnya
        }

        String[] hari = new String[jumlahHari];
        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputBeratCucian(sc, data, layanan, hari);
        tampilTabel(data, layanan, hargaPerKg, hari);
        tampilLayananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxSibuk]);

        hitungPendapatan(data, layanan, hargaPerKg);

        sc.close();
    }
}