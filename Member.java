public class Member extends User {

    // override method dari class User buat nampilin akses member
    @Override
    public void tampilkanAkses() {
        System.out.println("Member dapat melihat daftar lagu dan mencari lagu");
    }

    // method buat liat semua daftar lagu yang ada di array playlist
    public void lihatDaftarLagu(Lagu[] playlist) {
        boolean adaLagu = false; // penanda buat ngecek ada lagu atau kosong

        System.out.println("\n===== DAFTAR LAGU =====");

        // loop satu satu isi array playlist
        for (int i = 0; i < playlist.length; i++) {
            // cek dulu biar ga error kalo index nya masih null
            if (playlist[i] != null) {
                System.out.println("Lagu ke-" + (i + 1));
                playlist[i].tampilkanInfo();
                System.out.println("---------------------------");
                adaLagu = true;
            }
        }

        // kalo setelah dicek semua masih false, berarti playlist kosong
        if (adaLagu == false) {
            System.out.println("Playlist masih kosong.");
        }
    }

    // method buat nyari lagu berdasarkan judul yang dimasukin
    public void cariLagu(Lagu[] playlist, String judul) {
        boolean ketemu = false; // buat nandain lagunya ketemu atau ngga

        System.out.println("\nMencari lagu: " + judul);

        // ngecek semua isi array satu persatu pake perulangan for
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] != null) {
                // equalsIgnoreCase biar huruf besar kecilnya ga ngaruh
                if (playlist[i].getJudul().equalsIgnoreCase(judul)) {
                    System.out.println("Lagu ditemukan!");
                    playlist[i].tampilkanInfo();
                    ketemu = true;
                    break; // langsung berhenti soalnya udah ketemu
                }
            }
        }

        // kalo udah selesai muter tapi belum ketemu juga
        if (ketemu == false) {
            System.out.println("Lagu dengan judul \"" + judul + "\" tidak ditemukan.");
        }
    }

    // method buat ngehitung rata rata durasi lagu di dlam playlist
    public void hitungRataRataDurasi(Lagu[] playlist) {
        double totalDurasi = 0;
        int jumlahLagu = 0;

        // jumlahin semua durasi lagu yang tidak null
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] != null) {
                totalDurasi = totalDurasi + playlist[i].getDurasi();
                jumlahLagu = jumlahLagu + 1;
            }
        }

        // handle supaya tidak dibagi 0 kalo playlis kosong
        if (jumlahLagu > 0) {
            double rataRata = totalDurasi / jumlahLagu;
            System.out.printf("\nRata-rata durasi lagu: %.2f menit\n", rataRata);
        } else {
            System.out.println("\nPlaylist kosong, rata-rata durasi tidak bisa dihitung.");
        }
    }
}
