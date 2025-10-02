import java.util.Scanner;

public class NilaiMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data mahasiswa
        System.out.print("Masukkan NPM           : ");
        String npm = input.nextLine();
        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = input.nextLine();
        System.out.print("Masukkan Nilai Kehadiran: ");
        double hadir = input.nextDouble();
        System.out.print("Masukkan Nilai Tugas   : ");
        double tugas = input.nextDouble();
        System.out.print("Masukkan Nilai UTS     : ");
        double uts = input.nextDouble();
        System.out.print("Masukkan Nilai UAS     : ");
        double uas = input.nextDouble();

        // Hitung nilai akhir
        double nilaiAkhir = (0.10 * hadir) + (0.20 * tugas) + (0.30 * uts) + (0.40 * uas);

        // Tentukan grade
        char grade;
        String keterangan;
        if (nilaiAkhir <= 45) {
            grade = 'E'; keterangan = "KURANG SEKALI";
        } else if (nilaiAkhir <= 55) {
            grade = 'D'; keterangan = "KURANG";
        } else if (nilaiAkhir <= 65) {
            grade = 'C'; keterangan = "CUKUP";
        } else if (nilaiAkhir <= 75) {
            grade = 'B'; keterangan = "BAIK";
        } else {
            grade = 'A'; keterangan = "ISTIMEWA";
        }

        // Output
        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.println("NPM Mahasiswa : " + npm);
        System.out.println("Nama Mahasiswa: " + nama);
        System.out.println("Nilai Akhir   : " + nilaiAkhir);
        System.out.println("Grade         : " + grade);
        System.out.println("Keterangan    : " + keterangan);
    }
}
