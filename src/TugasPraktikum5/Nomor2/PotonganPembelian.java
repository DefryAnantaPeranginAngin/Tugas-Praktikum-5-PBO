package TugasPraktikum5.Nomor2;

import java.util.Scanner;

/**
 *
 * @author Defry Ananta
 */

public class PotonganPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input total pembelian
        System.out.print("Total pembelian = Rp. ");
        double totalPembelian = input.nextDouble();

        // Hitung potongan
        double potongan;
        if (totalPembelian < 50000) {
            potongan = 0.05 * totalPembelian;
        } else {
            potongan = 0.20 * totalPembelian;
        }

        // Hitung total bayar
        double totalBayar = totalPembelian - potongan;

        // Output hasil
        System.out.println("Besarnya potongan Rp. " + potongan);
        System.out.println("Jumlah yang harus dibayarkan Rp. " + totalBayar);

        input.close();
    }
}