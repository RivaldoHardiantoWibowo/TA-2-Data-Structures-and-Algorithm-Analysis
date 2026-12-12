/*
 * Tugas Kelompok 2 - Week 4: Arrays and its Operations
 * Mata Kuliah : TCCA - LEC | Data Structures and Algorithm Analysis | Group-5
 *
 * Anggota:
 * 1. Endranio Palupi                (2902851061)
 * 2. Azha Fabian Faizara            (2902838684)
 * 3. Rivaldo Hardianto Wibowo       (2902871201)
 * 4. Dini Salsabilla Febrika Putri  (2902858370)
 */

import java.util.Locale;
import java.util.Scanner;

public class PlaylistArray {

    Lagu[] playlist = new Lagu[10];
    int jumlah = 0;
    Scanner scanner = new Scanner(System.in);

    // Traversal: menelusuri array dari indeks 0 sampai jumlah - 1
    // lalu menampilkan setiap lagu. Kompleksitas O(n).
    void tampilkanSemuaLagu() {
        if (jumlah == 0) {
            System.out.println("Tidak ada lagu dalam playlist.");
            return;
        } else {
            System.out.println("Daftar Lagu dalam Playlist:");
            for (int i = 0; i < jumlah; i++) {
                System.out.printf("%d. ", i + 1);
                playlist[i].tampilkanInfo();
            }

        }
    }

    // Insertion: memeriksa kapasitas, lalu menyimpan lagu di indeks jumlah.
    // Penyimpanan O(1); penampilan playlist setelahnya membuat metode ini O(n).
    void tambahLagu() {
        if (jumlah == playlist.length) {
            System.out.println("Playlist sudah penuh");
            return;
        }

        System.out.print("Masukkan judul lagu: ");
        String judul = scanner.nextLine();
        System.out.print("Masukkan artis: ");
        String artis = scanner.nextLine();
        System.out.print("Masukkan durasi (dalam menit): ");
        double durasi;

        try{
            durasi = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Durasi tidak valid. Lagu tidak ditambahkan.");
            return;
        }

        playlist[jumlah] = new Lagu(judul, artis, String.valueOf(durasi));
        jumlah++;
        System.out.println("Lagu berhasil ditambahkan ke playlist.");
        tampilkanSemuaLagu();
    }

    // Linear search: membandingkan judul satu per satu dari indeks 0
    // (tidak peduli huruf besar/kecil). Mengembalikan indeks lagu, atau -1
    // jika tidak ditemukan. Kompleksitas O(n).
    int cariIndex(String judul) {
        for (int i = 0; i < jumlah; i++) {
            if (playlist[i].judul.equalsIgnoreCase(judul)) {
                return i;
            }
        }
        return -1;
    }

    // Searching: meminta judul dari pengguna, memanggil cariIndex(),
    // lalu menampilkan hasil pencarian. Kompleksitas O(n).
    void cariLagu () {
        System.out.print("Masukkan judul lagu yang ingin dicari: ");
        String judul = scanner.nextLine();
        int index = cariIndex(judul);
        if (index != -1) {
            System.out.println("Lagu ditemukan:");
            playlist[index].tampilkanInfo();
        } else {
            System.out.println("Lagu tidak ditemukan dalam playlist.");
        }
    }

    // Deletion: mencari lagu berdasarkan judul, lalu menggeser semua elemen
    // setelahnya satu posisi ke kiri agar array tetap rapat. Kompleksitas O(n).
    void hapusLagu(){
        System.out.print("Masukan judul yang ingin dihapus :");
        String judul = scanner.nextLine();
        int index = cariIndex(judul);

        // Jika judul tidak ditemukan, hentikan proses agar tidak error
        if (index == -1) {
            System.out.println("Lagu tidak ditemukan dalam playlist.");
            return;
        }

        // Geser elemen ke kiri untuk menutup celah bekas lagu yang dihapus
        for (int i = index; i < jumlah - 1; i++) {
            playlist[i] = playlist[i + 1];
        }
        playlist[jumlah - 1] = null; // kosongkan slot terakhir
        jumlah--;
        System.out.println("Lagu berhasil dihapus dari playlist.");
        tampilkanSemuaLagu();
    }

    // Sorting: Bubble Sort berdasarkan durasi, dari terpendek ke terpanjang (ascending).
    // Dua perulangan bersarang membandingkan elemen yang berdekatan, lalu menukarnya
    // jika urutannya salah. Kompleksitas O(n^2).
    void urutkanLaguBerdasarkanDurasi() {
        if (jumlah == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        System.out.println("\n=== Sebelum Pengurutan ===");
        tampilkanSemuaLagu();

        for (int i = 0; i < jumlah - 1; i++) {
            for (int j = 0; j < jumlah - i - 1; j++) {
                if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {
                    // Menukar posisi kedua lagu
                    Lagu temp = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = temp;
                }
            }
        }

        System.out.println("\n=== Sesudah Pengurutan (Ascending) ===");
        tampilkanSemuaLagu();
    }


    // Program utama: menampilkan menu interaktif dan menjalankan operasi
    // sesuai pilihan pengguna sampai memilih "Keluar".
    public static void main(String[] args) {
        PlaylistArray app = new PlaylistArray();

        app.playlist[0] = new Lagu("Shape of You", "Ed Sheeran", "3.53");
        app.playlist[1] = new Lagu("Blinding Lights", "The Weeknd", "3.20");
        app.playlist[2] = new Lagu("Dance Monkey", "Tones and I", "3.29");
        app.jumlah = 3;

        String pilihan;
        do {
            System.out.println("\n=== MENU PLAYLIST MUSIK ===");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Urutkan berdasarkan durasi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = app.scanner.nextLine();

            switch (pilihan) {
                case "1":
                    app.tampilkanSemuaLagu();
                    break;
                case "2":
                    app.tambahLagu();
                    break;
                case "3":
                    app.hapusLagu();
                    break;
                case "4":
                    app.cariLagu();
                    break;
                case "5":
                    app.urutkanLaguBerdasarkanDurasi();
                    break;
                case "6":
                    System.out.println("Terima kasih telah menggunakan aplikasi playlist musik.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (!pilihan.equals("6"));
    }
}

// Class Lagu: menyimpan data satu lagu (judul, artis, durasi).
class Lagu {
    String judul;
    String artis;
    String durasi;

    Lagu(String judul, String artis, String durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Mengubah durasi (String) menjadi double agar bisa dibandingkan saat sorting
    double getDurasi() {
        return Double.parseDouble(durasi);
    }

    // Menampilkan informasi lagu dalam format: judul - artis (durasi menit)
    void tampilkanInfo() {
        System.out.printf(Locale.US, "%s - %s (%.2f menit)%n", judul, artis, getDurasi());
    }

}