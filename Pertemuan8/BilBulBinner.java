package Pertemuan8;
class Biner{
    void konversi(int n){
        String bin = "";
        for (int i=n; i>0; i=i /2){
            bin =(i%2)+bin;
        }
        System.out.println(n+" = "+bin);
    }
}
public class BilBulBinner{
    public static void main(String[]args){
        Biner b = new Biner();
        b.konversi(50);
    }
}