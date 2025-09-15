import java.util.Scanner;
public class PerulanganBuAulAngka {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
            boolean kondisi = true;
            int counter = 0;
            int angka = 5;
            System.out.println("Selamat datang di permainan tebak angka misterius");

            while (kondisi) {
                System.out.println("Masukkan angka misterius untuk berhenti [1-10]");
                int jawab = input.nextInt();

                if (jawab == angka) {
                    kondisi = false;
                }
                counter++;  
            }
            System.out.println("terimakasih telah bermain, anda telah mengulang sebanyak " + counter + " kali.");
    }
}
