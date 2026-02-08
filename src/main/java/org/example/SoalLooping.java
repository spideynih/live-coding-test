package org.example.livecoding;

public class SoalLooping {

    public static void main(String[] args) {

        System.out.println("=== SOAL 2: KASIR MINIMARKET ===");
        System.out.println("Menghitung total penjualan hari ini...\n");

        int[] transaksi = {45000, 75000, 30000, 120000, 55000};

        int totalPenjualan = 0;
        int nomor = 1;

        for (int t : transaksi) {
            System.out.println("Transaksi " + nomor + ": Rp " + t);
            totalPenjualan += t;
            nomor++;
        }

        System.out.println("\n==============================");

        int jumlahTransaksi = nomor - 1;

        System.out.println("Total Penjualan: Rp " + totalPenjualan);
        System.out.println("Jumlah Transaksi: " + jumlahTransaksi);
    }
}
