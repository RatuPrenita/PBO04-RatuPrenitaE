package Pertemuan8;
class Berpangkat{
    void hitung(int basis, int eksponen){
        int hasil = 1;
        for (int i=0;i<eksponen; i++){
            hasil =hasil*basis;
        }
        System.out.println(basis + " pangkat " + eksponen + " = " + hasil);
    }
}
public class NilaiBerpangkat{
    public static void main(String[] args) {
        Berpangkat p = new Berpangkat();
        p.hitung(2, 10);
    }
}