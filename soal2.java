
package tugas7;


import java.util.Scanner;

public class soal2 {

    static int hitungKeliling(int panjang, int lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int panjang = input.nextInt();

        System.out.print("Masukkan lebar: ");
        int lebar = input.nextInt();

        int hasil = hitungKeliling(panjang, lebar);

        System.out.println("Keliling persegi panjang: " + hasil);
    }
}


