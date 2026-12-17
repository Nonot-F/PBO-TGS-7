
package tugas7;


class Mahasiswa {
    String nama;
    String jurusan;

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Jurusan: " + jurusan);
    }
}


public class Soal1 {
    public static void main(String[] args) {

        Mahasiswa mhs = new Mahasiswa();

        mhs.nama = "Fajar";
        mhs.jurusan = "Teknik Informatika";

        mhs.tampilkanData();
    }
}

