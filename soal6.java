
package tugas7;


class Civitas {
    String nama;
    String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampilkanData() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
    }
}

class Dosen extends Civitas {
    Dosen(String nama) {
        super(nama, "Dosen");
    }
}


class Mahasiswa extends Civitas {
    Mahasiswa(String nama) {
        super(nama, "Mahasiswa");
    }
}


class Staff extends Civitas {
    Staff(String nama) {
        super(nama, "Staff");
    }
}

public class soal6 {
    public static void main(String[] args) {

        Dosen dosen = new Dosen("Pak Budi");
        Mahasiswa mahasiswa = new Mahasiswa("Fajar");
        Staff staff = new Staff("Bu Siti");

        System.out.println("=== CIVITAS AKADEMIKA ===");

        dosen.tampilkanData();
        System.out.println();

        mahasiswa.tampilkanData();
        System.out.println();

        staff.tampilkanData();
    }
}

