import java.util.Scanner;

public class HitungIMT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data
        System.out.print("Masukkan Berat Badan (kg): ");
        double bb = input.nextDouble();
        System.out.print("Masukkan Tinggi Badan (m) : ");
        double tb = input.nextDouble();

        // Rumus IMT
        double imt = bb / (tb * tb);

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

        // Output
        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.println("IMT       : " + imt);
        System.out.println("Kategori  : " + kategori);
    }
}