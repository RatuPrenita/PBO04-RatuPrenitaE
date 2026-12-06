
package Pertemuan9;
class Hewan{
    public String kaki;
    protected String conth;

    Hewan(String kaki, String conth) {
        this.kaki = kaki;
        this.conth = conth;
    }
    
    void info(){
        System.out.println("Kaki = "+kaki);
        System.out.println("Contoh Hewan = "+conth);
    }
}

class KakiDua extends Hewan{
    KakiDua(){
    super("Dua","kangguru, ayam, bebek");
    }
}

class KakiEnam extends Hewan{
    KakiEnam(){
        super("Enam","Capung, Nyamuk, Kupu-Kupu");
    }
}

class KakiEmpat extends Hewan{
    KakiEmpat(){
        super("Empat","Kucing, Anjani, Kuda");
    }
}

class KakiDelapan extends Hewan{
    KakiDelapan(){
        super("Delapan","Kepiting, Belalang, Laba-Laba");
    }
}

public class MacamHewan {
    public static void main(String[] args) {
        KakiDua u = new KakiDua();
        KakiEnam e = new KakiEnam();
        KakiEmpat t = new KakiEmpat();
        KakiDelapan d = new KakiDelapan();
        
        System.out.println("Hewan Kaki Dua : ");
        u.info();
        System.out.println("\nHewan Kaki Enam : ");
        e.info();
        System.out.println("\nHewan Kaki Empat : ");
        t.info();
        System.out.println("\nHewan Kaki Delapan : ");
        d.info();
    }
}
