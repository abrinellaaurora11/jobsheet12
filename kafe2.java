 import java.util.Scanner;
 public class kafe2 {
   public static void main (String [] args) {
    Menu();
    }
    public static void Menu() {
        System.out.println("====== Menu RESTO KAFE ======");
        System.out.println("1.Kopi Hitam - Rp 15,000");
        System.out.println("2.Cappuccino - Rp 20,000");
        System.out.println("3.Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");  
        System.out.println("5. Roti Bakar - Rp 10,000");  
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("=====================================");
        System.out.println("Silahkan pilih menu yang Anda inginkan. ");
}
}
 public static int hitungHargaTotal(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

        return hargaTotal;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan jumlah item yang ingin Anda pesan: ");
        int banyakItem = sc.nextInt();

        int totalBayar = hitungHargaTotal(pilihanMenu, banyakItem);

        System.out.println("Total harga untuk pesanan Anda: Rp " + totalBayar);
        
    }
    
