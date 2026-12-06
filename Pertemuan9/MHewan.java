
package Pertemuan9;
class Hewan{
    String nama;
    void makan(){
        System.out.println(nama+" Makan Ikan");
    }
}
class Kucing extends Hewan{
    String display(){
        return nama;
    }
}
public class MHewan {
    public static void main(String[] args) {
        Kucing k = new Kucing();
        k.nama="Blackie";
        k.makan();
    }
}
