package org.example;

public class SoalFunction {

    static SoalFunction test = new SoalFunction();

    public static void main(String[] args) {
        System.out.println("=== SOAL 1: TOKO BUAH PAK BUDI ===\n");

        test.toko("Apel", 25000, 2.5f);
        test.toko("Jeruk", 20000, 3.0f);
        test.toko("Mangga", 30000, 1.5f);
    }


    public void toko(String buah, int harga, float berat) {
        System.out.println(" Buah: " + buah);
        System.out.println(" Harga per kg: Rp" + harga);
        System.out.println(" Berat: " + berat + "kg");
        double total = harga * berat;
        System.out.println("------------------------------");
        System.out.println(" Total: Rp" + total + "\n");

    }
}
