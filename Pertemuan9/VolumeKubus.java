
package Pertemuan9;

class Kubus{
    private int sisi;

    void setSisi(int sisi){
        this.sisi = sisi;
    }
    int getSisi() {
        return this.sisi;
    } 
    
}

class Volume extends Kubus{
    public int hitung(){
        int e = getSisi();
        return e*e*e;
    }
            
}
public class VolumeKubus {
    public static void main(String[] args) {
        Volume s = new Volume();
        s.setSisi(4);
        System.out.println("Volume Kubus : "+s.hitung());
    }
}
