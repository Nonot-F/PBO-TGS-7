
package tugas7;


public class soal5{

    static void hitungMundur(int angka) {

        if (angka == 0) {
            System.out.println("Selesai!");
        } else {
            System.out.println(angka);

            // Method memanggil dirinya sendiri
            hitungMundur(angka - 1);
        }
    }

    public static void main(String[] args) {
        hitungMundur(5);
    }
}

