package TugasPraktikum5.Nomor3;

import java.util.Scanner;

/**
 *
 * @author Defry Ananta
 */

public class HitungIMT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input berat badan dan tinggi badan
        System.out.print("Masukkan berat badan (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan tinggi badan (meter): ");
        double tinggi = input.nextDouble();

        // Hitung IMT
        double imt = berat / (tinggi * tinggi);

        // Tentukan kategori
        String kategori;
        if (imt <= 18.4) {
            kategori = "Berat Badan Kurang";
        } else if (imt <= 24.9) {
            kategori = "Berat Badan Ideal";
        } else if (imt <= 29.9) {
            kategori = "Berat Badan Lebih";
        } else if (imt <= 39.9) {
            kategori = "Gemuk";
        } else {
            kategori = "Sangat Gemuk";
        }

        // Output hasil
        System.out.println("\n===== HASIL PERHITUNGAN IMT =====");
        System.out.println("Berat Badan : " + berat + " kg");
        System.out.println("Tinggi Badan : " + tinggi + " m");
        System.out.println("Nilai IMT : " + imt);
        System.out.println("Kategori : " + kategori);

        input.close();
    }
}