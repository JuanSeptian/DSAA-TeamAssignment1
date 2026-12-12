// Identitas kelompok: [isi nama dan NIM anggota kelompok]

public class Admin extends User {

    // Method untuk menampilkan akses Admin
    @Override
    public void tampilkanAkses() {
        System.out.println("Admin dapat menambahkan lagu");
    }

    // Method untuk menambahkan lagu ke playlist
    public void tambahLagu(Lagu[] playlist, Lagu laguBaru) {
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] == null) {
                playlist[i] = laguBaru;
                System.out.println("Lagu berhasil ditambahkan");
                return;
            }
        }

        System.out.println("Playlist penuh");
    }
}
