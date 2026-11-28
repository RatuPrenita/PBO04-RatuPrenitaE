
package Pertemuan8;
class Angka {
    int nilai;

    Angka(int nilai){
        this.nilai = nilai;
    }
}
class Barisan {
    void kali(Angka ank) {
        ank.nilai = ank.nilai * 2;
    }
}
public class BarisanAngka {
    public static void main(String[] args) {
        Angka a = new Angka(6);
        Barisan b = new Barisan();

        System.out.println(a.nilai);
        for (int i = 1; i < 5; i++) {
            b.kali(a); 
            System.out.println(a.nilai);
        }
    }
}
