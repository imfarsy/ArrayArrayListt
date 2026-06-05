package bagian2.arraylist;

import java.util.ArrayList; //wajib di-import, ArrayList ada di paket java.util (sesuai modul)

public class Latihan3 {

    public static void main(String[] args) {

        //arrayList sama kaya array tapi ukuranny bisa nambah/berkurang sendiri alias otomatis
        //<String> artinya isinya khusus String
        ArrayList<String> mahasiswa = new ArrayList<>();

        //.add(), tambahin elemen ke paling belakang
        mahasiswa.add("Andi");
        mahasiswa.add("Budi");
        mahasiswa.add("Citra");

        //print langsung bisa, otomatis tampil dalam format berurutan
        System.out.println("Isi list  : " + mahasiswa);

        //.size(), jmlh elemen (beda sama array yang pakai .length)
        System.out.println("Jumlah    : " + mahasiswa.size());

        //.get(i), ambil elemen di posisi i (beda sama array yang pakai [i])
        System.out.println("Index 1   : " + mahasiswa.get(1));
    }
}

