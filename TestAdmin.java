// Identitas kelompok: [isi nama dan NIM anggota kelompok]

public class TestAdmin {

    // Menguji akses Admin, penambahan lagu, dan playlist penuh.
    public static void main(String[] args) {
        Lagu[] playlist = new Lagu[2];
        Admin admin = new Admin();

        // Tipe variabel User, tetapi method milik Admin yang dijalankan.
        User pengguna = admin;
        pengguna.tampilkanAkses();

        // Dua lagu pertama dapat dimasukkan ke array.
        admin.tambahLagu(playlist, new Lagu("Blue", "Yung Kai", 3.57));
        admin.tambahLagu(playlist, new Lagu("Night Changes", "One Direction", 3.77));

        // Lagu ketiga tidak dapat masuk karena array sudah penuh.
        admin.tambahLagu(playlist, new Lagu("Die With A Smile", "Lady Gaga & Bruno Mars", 4.18));

        // Menampilkan lagu yang berhasil disimpan.
        System.out.println("\n===== ISI PLAYLIST =====");
        for (Lagu lagu : playlist) {
            if (lagu != null) {
                lagu.tampilkanInfo();
                System.out.println("---------------------------");
            }
        }
    }
}
