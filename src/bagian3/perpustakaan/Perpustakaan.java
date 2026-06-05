package bagian3.perpustakaan;

import java.util.ArrayList;

//class ini bertugas MENGELOLA kumpulan buku
//jadi class ini tdk tau detail buku, class ini cukup pakai method milik class Buku

public class Perpustakaan {

    //ArrayList yg isinya objek Buku, jadi inilah "rak buku" digital
    private ArrayList<Buku> koleksi = new ArrayList<>();

    //tambah satu buku ke rak
    public void tambahBuku(Buku buku) {
        koleksi.add(buku);
    }

    //tampilkan semua buku di rak dgn nomor urut
    public void tampilkanKoleksi() {
        System.out.println("-- Koleksi Perpustakaan --");
        for (int i = 0; i < koleksi.size(); i++) {
            Buku b = koleksi.get(i);       //ambil objek Buku dari list
            System.out.println((i + 1) + ". " + b.info()); //panggil method info() milik Buku
        }
    }

    //cari buku berdsrkan judul, kalo ketemu tandai sebagai dipinjam
    public void pinjamBuku(String judul) {
        for (Buku b : koleksi) {
            if (b.getJudul().equals(judul)) { //.equals() untuk bandingkan String
                if (b.isDipinjam()) {
                    System.out.println(judul + " sedang dipinjam.");
                } else {
                    b.setDipinjam(true);
                    System.out.println(judul + " berhasil dipinjam.");
                }
                return; //berhenti cari stlh ketemu
            }
        }
        //kalo looping selesai tapi tdk return, berarti tdk ditemukan
        System.out.println("Buku " + judul + " tidak ditemukan.");
    }

    //kembalikan buku, ubah status jadi tdk dipinjam
    public void kembalikanBuku(String judul) {
        for (Buku b : koleksi) {
            if (b.getJudul().equals(judul)) {
                b.setDipinjam(false); //balik ke tersedia
                System.out.println(judul + " telah dikembalikan.");
                return;
            }
        }
        System.out.println("Buku " + judul + " tidak ditemukan.");
    }

    //tampilkan semua buku dari penulis tertentu
    public void cariPenulis(String penulis) {
        System.out.println("== Buku karya " + penulis + " ==");
        boolean ditemukan = false;
        for (Buku b : koleksi) {
            // equalsIgnoreCase, bandingkan tapi abaikan huruf besar or kecil
            if (b.getPenulis().equalsIgnoreCase(penulis)) {
                System.out.println("  - " + b.info());
                ditemukan = true;
            }
        }
        if (!ditemukan) System.out.println("  Tidak ada buku dari penulis tersebut.");
    }

    //hitung brp buku yang blm dipinjam
    public int jumlahTersedia() {
        int jumlah = 0;
        for (Buku b : koleksi) {
            if (!b.isDipinjam()) jumlah++; //! yg artinya NOT or kebalikan
        }
        return jumlah;
    }
}