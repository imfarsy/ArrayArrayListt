package bagian2.arraylist;

import java.util.ArrayList;

public class Latihan4 {
    
    public static void main(String[] args) {
        ArrayList<String> buah = new ArrayList<>();
        buah.add("Apel");
        buah.add("Mangga");
        buah.add("Jeruk");
        System.out.println("Awal   : " + buah);

        //.add(indeks, nilai), sisipkan di posisi tertentu
        //yg lain otomatis bergeser ke knn
        buah.add(1, "Pisang");
        System.out.println("Sisip  : " + buah);

        //.set(indeks, nilai), ganti isi di posisi tertentu
        buah.set(0, "Anggur");
        System.out.println("Ganti  : " + buah);

        //.remove("nilai"), hapus elemen berdasarkan isinya (bukan posisi)
        buah.remove("Jeruk");
        System.out.println("Hapus  : " + buah);

        //.contains(), cek apakh suatu nilai ada di list, hasilnya true or false
        System.out.println("Ada Apel? : " + buah.contains("Apel"));

        System.out.println("Jumlah    : " + buah.size());
    }
}
