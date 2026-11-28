
package Pertemuan8;

class Fktrl{
    double hit(int n){
        double hasil = 1;
        for(int i=2;i<=n;i++){
            hasil *=i;
        }
        return hasil;
    }
}

public class NilaiFaktorial {
    public static void main(String[] args) {
        Fktrl fl = new Fktrl();
        System.out.println("faktorial 7 adalah = "+fl.hit(7));
    }
}
