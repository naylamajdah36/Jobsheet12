import java.util.Scanner;

public class Kafe17 {
    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("================================");
        System.out.println("Silakan pilih menu yang anda inginkan.");
    }
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
    }
    public static int hitungTotalHarga17(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalHarga = 0;
        String lagi = "y";

        while (lagi.equalsIgnoreCase("y")) {
            System.out.print("\nMasukkan nomor menu yang ingin anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if(pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang dipesan: ");
                int banyakItem = sc.nextInt();
                totalHarga = totalHarga + hitungTotalHarga17(pilihanMenu, banyakItem);
            }
             System.out.print("Apakah Anda ingin memesan lagi? (y/n): ");
             lagi = sc.next();
        }

        System.out.println("Total harga untuk pesanan Anda: Rp" + totalHarga);
    }
}