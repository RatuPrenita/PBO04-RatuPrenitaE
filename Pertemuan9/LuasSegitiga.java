
package Pertemuan9;
class Segitiga{
    protected int alas,tinggi; 

    public Segitiga(int alas, int tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    void info(){
        double luas = 0.5*alas*tinggi;
        System.out.println("Luas Persegi : "+luas);
    }
}
public class LuasSegitiga {
    public static void main(String[] args) {
        Segitiga s = new Segitiga(3, 5);
        
        s.info();
    }
}
