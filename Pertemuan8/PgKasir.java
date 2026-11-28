
package Pertemuan8;

class Kasir{
    double hargaBarang,jmlBarang,diskon,totHarga; 
    Kasir(double hargaBarang){
        this.hargaBarang = hargaBarang;
        this.jmlBarang=1;
        hitTot();
    }

    Kasir(double hargaBarang, int jmlBarang) {
        this.hargaBarang = hargaBarang;
        this.jmlBarang = jmlBarang;
        hitTot();
    }

    Kasir(double hargaBarang, int jmlBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jmlBarang = jmlBarang;
        this.diskon = diskon;
       hitTot();
    }
    
void hitTot(){
double total = hargaBarang * jmlBarang;
totHarga= total-(total*diskon/100);
}

void haisl(){
    System.out.println("Harga Barang : "+ hargaBarang);
    System.out.println("Jumlah Barang : "+ jmlBarang);
    System.out.println("Diskon : "+ diskon);
    System.out.println("Total Harga : "+ totHarga);
}
}

public class PgKasir {
    public static void main(String[] args) {
        Kasir k1 = new Kasir(1000);
        Kasir k2 = new Kasir(2000, 2);
        Kasir k3 = new Kasir(10000, 5, 10);
        k1.haisl();
        System.out.println("----");
        k2.haisl();
        System.out.println("----");
        k3.haisl();
    }
}
