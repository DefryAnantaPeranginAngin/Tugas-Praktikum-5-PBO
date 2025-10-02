package TugasPraktikum5.Nomor1;

import java.util.Scanner;

/**
 *
 * @author Defry Ananta
 */

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data mahasiswa
        System.out.print("NPM : ");
        String npm = input.nextLine();

        System.out.print("Nama Mahasiswa : ");
        String nama = input.nextLine();

        System.out.print("Nilai Kehadiran : ");
        double kehadiran = input.nextDouble();

        System.out.print("Nilai Tugas : ");
        double tugas = input.nextDouble();

        System.out.print("Nilai UTS : ");
        double uts = input.nextDouble();

        System.out.print("Nilai UAS : ");
        double uas = input.nextDouble();

        // Buat objek mahasiswa
        Mahasiswa mhs = new Mahasiswa(npm, nama, kehadiran, tugas, uts, uas);

        // Hitung nilai akhir, grade, dan keterangan
        double nilaiAkhir = HitungNilai.hitungNilaiAkhir(mhs);
        String grade = HitungNilai.tentukanGrade(nilaiAkhir);
        String keterangan = HitungNilai.tentukanKeterangan(grade);

        // Output hasil
        System.out.println("\n===== HASIL KALKULASI NILAI =====");
        System.out.println("NPM Mahasiswa : " + mhs.getNpm());
        System.out.println("Nama Mahasiswa : " + mhs.getNama());
        System.out.println("Nilai Rata-rata : " + nilaiAkhir);
        System.out.println("Grade : " + grade);
        System.out.println("Keterangan : " + keterangan);

        input.close();
    }
}