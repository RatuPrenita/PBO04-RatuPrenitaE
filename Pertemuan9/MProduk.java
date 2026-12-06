
package Pertemuan9;
class Produk{
    String judul,penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
   
}
class Komik extends Produk{
    Komik(String judul, String penulis){
        super(judul,penulis);
    }
            
    void getInfoProduk(){
        System.out.println("Komik");
        System.out.println("Judul Komik "+judul);
        System.out.println("Nama Penulis "+penulis);
        
    }
}

class Games extends Produk{
    Games(String judul, String penulis){
        super(judul,penulis);
    }
    void getInfoProduk(){
        System.out.println("\nGames");
        System.out.println("Judul Games"+judul);
        System.out.println("Nama Penulis"+penulis);
    }
}


public class MProduk {
    public static void main(String[] args) {
        Komik k = new Komik("Moon", "Rra");
        Games g = new Games("Moonlight", "jake");
  
        k.getInfoProduk();
        g.getInfoProduk();
    }
}
