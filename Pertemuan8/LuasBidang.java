
package Pertemuan8;

class LsBidang{
    int panjang, lebar;
    LsBidang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    double Ls(){
        return panjang*lebar;
    }
    
    double hitam(LsBidang putih){
        return this.Ls()-putih.Ls();
    } 
}
public class LuasBidang {
    public static void main(String[] args) {
           LsBidang htm = new LsBidang(10, 5);
           LsBidang pth = new LsBidang(8, 4);
           System.out.println("Luas hitam : "+htm.hitam(pth));
    }
}
