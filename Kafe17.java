import java.util.Scanner;
public class Kafe17 {

        static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pelanggan : ");
        String nama = sc.nextLine();

        System.out.print("Member (y/n)   : ");
        String status = sc.next();
        boolean member = status.equalsIgnoreCase("y");

        System.out.print("Jam kunjung    : ");
        int jam = sc.nextInt();

        Menu(nama, member, jam);
    }
}