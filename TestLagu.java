
public class TestLagu {
	
	public static void main(String[] args) {
		
		// Membuat objek lagu
        Lagu lagu1 = new Lagu("Blue", "Yung Kai", 3.57);

        // Menampilkan informasi lagu
        lagu1.tampilkanInfo();
        
        // Menguji getter
        System.out.println("\n===== TEST GETTER =====");

        System.out.println(lagu1.getJudul());
        System.out.println(lagu1.getArtis());
        System.out.println(lagu1.getDurasi());
        
        // Menguji setter
        System.out.println("\n===== TEST SETTER =====");

        lagu1.setJudul("Night Changes");
        lagu1.setArtis("One Direction");
        lagu1.setDurasi(3.77);

        // Menampilkan data setelah diubah
        lagu1.tampilkanInfo();
        
        // Menguji array objek Lagu
        System.out.println("\n===== TEST ARRAY =====");

        // Membuat array
        Lagu[] playlist = new Lagu[3];

        // Mengisi array dengan objek lagu
        playlist[0] = new Lagu("Blue", "Yung Kai", 3.57);
        playlist[1] = new Lagu("Night Changes", "One Direction", 3.77);
        playlist[2] = new Lagu("Die With A Smile", "Lady Gaga & Bruno Mars", 4.18);

        // Menampilkan setiap objek menggunakan for-each
        for (Lagu lagu : playlist) {
            lagu.tampilkanInfo();
            System.out.println("---------------------------");
        }

    }

}
