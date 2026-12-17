
package tugas7;


import java.util.Scanner;

class Mahasiswa {

    String nama;
    String npm;
    String kelas;

    // Constructor menggunakan this
    Mahasiswa(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampilkanData() {
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class soal7 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan NPM: ");
        String npm = input.nextLine();

        System.out.print("Masukkan Kelas: ");
        String kelas = input.nextLine();

        // Membuat objek mahasiswa
        Mahasiswa mhs = new Mahasiswa(nama, npm, kelas);

        // Menampilkan data
        mhs.tampilkanData();
    }
}

