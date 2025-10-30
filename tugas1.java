
import java.util.Scanner;
public class tugas1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int HARGA_TIKET = 50000;
        int jumlahPelanggan;
        int totalTiketTerjual = 0;
        double totalPenjualan = 0;

        System.out.print("Masukkan jumlah pelanggan hari ini: ");
        jumlahPelanggan = input.nextInt();

        for (int i = 1; i <= jumlahPelanggan; i++) {
            System.out.print("Masukkan jumlah tiket yang dibeli pelanggan ke-" + i + ": ");
            int jumlahTiket = input.nextInt();

            if (jumlahTiket < 0) {
                System.out.println("Jumlah tiket tidak valid! Harap masukkan ulang.");
                i--; 
                continue;
            }

            double totalHarga = jumlahTiket * HARGA_TIKET;
            double diskon = 0;

            if (jumlahTiket > 10) {
                diskon = 0.15 * totalHarga;
            } else if (jumlahTiket <= 4) {
                diskon = 0.10 * totalHarga;
            }

            totalHarga -= diskon;

            System.out.println("Diskon: Rp " + diskon);
            System.out.println("Total harga yang harus dibayar: Rp " + totalHarga);
            System.out.println("-----------------------------------------");

            totalTiketTerjual += jumlahTiket;
            totalPenjualan += totalHarga;
        
        }
        System.out.println("\n=== Laporan Penjualan Hari Ini ===");
        System.out.println("Total tiket terjual : " + totalTiketTerjual + " tiket");
        System.out.println("Total penjualan     : Rp " + totalPenjualan);
    
       
    }
}