// Identitas kelompok: [isi nama dan NIM anggota kelompok]

public class TestAdmin {

    // Menguji class Admin
    public static void main(String[] args) {
        Lagu[] playlist = new Lagu[2];
        Admin admin = new Admin();

        // Menguji hak akses Admin
        User pengguna = admin;
        pengguna.tampilkanAkses();

        // Menambahkan lagu ke playlist
        admin.tambahLagu(playlist, new Lagu("Blue", "Yung Kai", 3.57));
        admin.tambahLagu(playlist, new Lagu("Night Changes", "One Direction", 3.77));

        // Menguji saat playlist penuh
        admin.tambahLagu(playlist, new Lagu("Die With A Smile", "Lady Gaga & Bruno Mars", 4.18));

        // Menampilkan isi playlist menggunakan for-each
        System.out.println("\n===== ISI PLAYLIST =====");
        for (Lagu lagu : playlist) {
            if (lagu != null) {
                lagu.tampilkanInfo();
                System.out.println("---------------------------");
            }
        }
    }
}
