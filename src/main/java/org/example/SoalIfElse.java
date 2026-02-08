package org.example;

public class SoalIfElse {

    public static void main(String[] args) {
        System.out.println("=== SOAL 3: SISTEM PARKIR MALL ===\n");

        String jenisKendaraan = "Motor";
        int lamaParkir = 3;

        int totalBiaya = 0;

        System.out.println("Jenis Kendaraan: " + jenisKendaraan);
        System.out.println("Lama Parkir: " + lamaParkir + " jam\n");
        System.out.println("Perhitungan:");

        if (jenisKendaraan == "Motor") {
            int jamPertama = 2000;
            int jamBerikutnya = (lamaParkir - 1) * 1000;

            totalBiaya = jamPertama + jamBerikutnya;

            System.out.println("- Jam pertama: Rp " + jamPertama);
            System.out.println("- " + (lamaParkir - 1) + " jam berikutnya: Rp " + jamBerikutnya);

        } else if (jenisKendaraan == "Mobil") {
            int jamPertama = 5000;
            int jamBerikutnya = (lamaParkir - 1) * 2000;

            totalBiaya = jamPertama + jamBerikutnya;

            System.out.println("- Jam pertama: Rp " + jamPertama);
            System.out.println("- " + (lamaParkir - 1) + " jam berikutnya: Rp " + jamBerikutnya);

        } else if (jenisKendaraan == "Truk") {
            int jamPertama = 10000;
            int jamBerikutnya = (lamaParkir - 1) * 3000;

            totalBiaya = jamPertama + jamBerikutnya;

            System.out.println("- Jam pertama: Rp " + jamPertama);
            System.out.println("- " + (lamaParkir - 1) + " jam berikutnya: Rp " + jamBerikutnya);

        } else {
            System.out.println("Kendaraan tidak valid");
            return;
        }

        System.out.println("---------------------------");
        System.out.println("Total Biaya: Rp " + totalBiaya);
    }
}

