import java.util.Scanner;

public class PotonganPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input total pembelian
        System.out.print("Masukkan Total Pembelian: Rp ");
        double total = input.nextDouble();

        double potongan;
        if (total < 50000) {
            potongan = total * 0.05;
        } else {
            potongan = total * 0.20;
        }

        double bayar = total - potongan;

        // Output
        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.println("Total pembelian : Rp " + total);
        System.out.println("Besarnya potongan: Rp " + potongan);
        System.out.println("Jumlah bayar     : Rp " + bayar);
    }
}