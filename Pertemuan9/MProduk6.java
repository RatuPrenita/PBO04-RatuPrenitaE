
package Pertemuan9;
class Produk{
    String judul,penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
   
}
class Komik extends Produk{
    int jmlHalaman;
    Komik(String judul, String penulis,int jmlHalaman){
        super(judul,penulis);
        this.jmlHalaman=jmlHalaman;
    }        
    void getInfoProduk(){
        System.out.println("Komik");
        System.out.println("Judul Komik "+judul);
        System.out.println("Nama Penulis "+penulis);
        System.out.println("Jumlah "+jmlHalaman+" Halaman");
        
    }
}

class Games extends Produk{
    int wktMain;
    Games(String judul, String penulis, int wktMain){
        super(judul,penulis);
        this.wktMain=wktMain;
    }
    void getInfoProduk(){
        System.out.println("\nGames");
        System.out.println("Judul Games "+judul);
        System.out.println("Nama Penulis "+penulis);
        System.out.println("Waktu Main "+wktMain+" Jam");
    }
}


public class MProduk6 {
    public static void main(String[] args) {
        Komik k = new Komik("Moon", "Rra",300);
        Games g = new Games("Moonlight", "jake",2);
  
        k.getInfoProduk();
        g.getInfoProduk();
    }
}
