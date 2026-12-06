public class TestMember {

    // main method buat ngetes class Member
    public static void main(String[] args) {
        // bikin array playlist kapasitas 4, tapi diisi 3 dulu biar tau aman kalo ada yg null
        Lagu[] playlist = new Lagu[4];
        playlist[0] = new Lagu("Blue", "Yung Kai", 3.57);
        playlist[1] = new Lagu("Night Changes", "One Direction", 3.77);
        playlist[2] = new Lagu("Die With A Smile", "Lady Gaga & Bruno Mars", 4.18);

        Member member = new Member();

        // tes polymorphism dari class User ke Member
        User pengguna = member;
        pengguna.tampilkanAkses();

        // tes liat daftar semua lagu di playlist
        member.lihatDaftarLagu(playlist);

        // tes cari lagu yg ada di playlis
        member.cariLagu(playlist, "Night Changes");

        // tes cari lagu pake huruf kecil semua
        member.cariLagu(playlist, "blue");

        // tes cari lagu yang ga ada
        member.cariLagu(playlist, "Perfect");

        // tes hitung rata rata durasi lagu
        member.hitungRataRataDurasi(playlist);

        // tes kalo playlistnya masih kosong
        Lagu[] playlistKosong = new Lagu[2];
        System.out.println("\n--- Tes Playlist Kosong ---");
        member.lihatDaftarLagu(playlistKosong);
        member.hitungRataRataDurasi(playlistKosong);
    }
}
