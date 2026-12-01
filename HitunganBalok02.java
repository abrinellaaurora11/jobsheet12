import java.util.Scanner;
public class HitunganBalok02 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int p, l,t, L, volume;
        
        System.out.print("Masukkan panjang : ");
        p = input.nextInt();
        System.out.print("Masukkan lebar : ");
        l = input.nextInt();
        System.out.print("Masukkan tinggi : ");
        t = input.nextInt();
       
        L= p*l;
        System.out.println("Luas persegi panjang adalah : " + L);
        volume = p * l * t;
        System.out.println("Volume balok adalah : " + volume);
        input.close();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah : " + L);

        volume = hitungVolume(p, l, t);
        System.out.println("Volume balok adalah : " + volume);
        input.close();
    }

    
    public static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    public static int hitungVolume(int panjang, int lebar, int tinggi) {
        return panjang * lebar * tinggi;
    }
}
