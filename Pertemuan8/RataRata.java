package Pertemuan8;
class Angka {
    double n1, n2, n3;
    Angka(double n1, double n2, double n3) {
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
    }
}

class Hasil {
    double rata;
    int jumlah;

    Hasil(double rata, int jumlah) {
        this.rata = rata;
        this.jumlah = jumlah;
    }
}

class Hitung {
    Hasil hitungRata(Angka n) {
        double total = n.n1 + n.n2 + n.n3;
        return new Hasil(total / 3, 3);
    }
}

public class RataRata {
    public static void main(String[] args) {
        Angka n = new Angka(60, 20, 80);
        Hitung h = new Hitung();

        Hasil hasil = h.hitungRata(n);

        System.out.println("Jumlah data = " + hasil.jumlah);
        System.out.println("Rata-rata = " + hasil.rata);
    }
}