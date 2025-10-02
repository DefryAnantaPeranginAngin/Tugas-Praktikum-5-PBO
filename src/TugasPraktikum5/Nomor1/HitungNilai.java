package TugasPraktikum5.Nomor1;

/**
 *
 * @author Defry Ananta
 */

public class HitungNilai {

    public static double hitungNilaiAkhir(Mahasiswa m) {
        return (0.10 * m.getNilaiKehadiran()) + (0.20 * m.getNilaiTugas()) +
               (0.30 * m.getNilaiUTS()) + (0.40 * m.getNilaiUAS());
    }

    public static String tentukanGrade(double nilaiAkhir) {
        if (nilaiAkhir >= 76 && nilaiAkhir <= 100) return "A";
        else if (nilaiAkhir >= 66) return "B";
        else if (nilaiAkhir >= 56) return "C";
        else if (nilaiAkhir >= 46) return "D";
        else return "E";
    }

    public static String tentukanKeterangan(String grade) {
        switch (grade) {
            case "A": return "ISTIMEWA";
            case "B": return "BAIK";
            case "C": return "CUKUP";
            case "D": return "KURANG";
            default: return "KURANG SEKALI";
        }
    }
}