import java.util.Scanner;

public class PerulanganBuAulHarga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean kondisi = true;
        int counter = 0;
        int totalHarga = 0;
        int harga;

        while (kondisi) {
            System.out.println("Berapa harga buku-buku yang anda beli? (Masukkan 0 untuk selesai)");
            harga = input.nextInt();

            if (harga == 0) {
                kondisi = false;
            } else {
                totalHarga += harga;
                counter++;
            }
        }
        System.out.println("Anda menginput sebanyak " + counter + " kali. Total harga buku yang anda beli adalah " + totalHarga);
    }
}
