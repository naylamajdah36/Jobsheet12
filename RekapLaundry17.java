import java.util.Scanner;

public class RekapLaundry17 {
    static void inputBeratCucian(Scanner sc, int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nInput berat cucian (kg) untuk layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, String[] hari) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-16s %-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-10s", h);
        }
        System.out.println("Total (kg)");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-16s Rp%-8d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println(totalPerLayanan(data, i));
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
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
        System.out.println("\nLayanan terberat: " + layanan[idxMax] + " (" + maxBerat + " kg)");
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
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            long pendapatanLayanan = (long) totalPerLayanan(data, i) * hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;
            System.out.println(layanan[i] + ": Rp" + pendapatanLayanan);
        }
        System.out.println("Total Pendapatan Keseluruhan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Gunakan mode input dinamis (3b)? (y/n): ");
        String mode = sc.next();
        sc.nextLine();

        int jumlahLayanan;
        int jumlahHari;
        String[] layanan;
        int[] hargaPerKg;
        String[] hari;

        if (mode.equalsIgnoreCase("y")) {
            System.out.print("Masukkan jumlah layanan: ");
            jumlahLayanan = sc.nextInt();
            System.out.print("Masukkan jumlah hari: ");
            jumlahHari = sc.nextInt();
            sc.nextLine();

            layanan = new String[jumlahLayanan];
            hargaPerKg = new int[jumlahLayanan];
            for (int i = 0; i < jumlahLayanan; i++) {
                System.out.print("Nama layanan ke-" + (i + 1) + ": ");
                layanan[i] = sc.nextLine();
                System.out.print("Harga/kg untuk " + layanan[i] + ": ");
                hargaPerKg[i] = sc.nextInt();
                sc.nextLine();
            }

            hari = new String[jumlahHari];
            for (int j = 0; j < jumlahHari; j++) {
                hari[j] = "Hari ke-" + (j + 1);
            }
        } else {
            jumlahLayanan = 4;
            jumlahHari = 6;
            layanan = new String[]{"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
            hargaPerKg = new int[]{6000, 8000, 5000, 12000};
            hari = new String[]{"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        }

        int[][] dataCucian = new int[jumlahLayanan][jumlahHari];
        inputBeratCucian(sc, dataCucian, layanan, hari);
        tampilTabel(dataCucian, layanan, hargaPerKg, hari);
        tampilLayananTertinggi(dataCucian, layanan);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk: " + hari[idxSibuk]);

        hitungPendapatan(dataCucian, layanan, hargaPerKg);
        sc.close();
    }
}