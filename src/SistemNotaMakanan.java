import java.util.ArrayList;

public class SistemNotaMakanan {
    static class Menu{
        public Menu(String namaMenu, int harga) {
            this.namaMenu = namaMenu;
            this.harga = harga;
        }

        public String namaMenu;
        public int harga;
    }

    public static float persen(int nilai){
        return nilai / 100;
    }

    public static ArrayList<Menu> listMenu = new ArrayList<Menu>();

    public static void AddMenu(String menuName,int price){
        Menu menu = new Menu(menuName,price);
        listMenu.add(menu);
    }

    public static void PrintNota(int tunai){
        System.out.println("--Nota Pembelian Restoran Il vento d'oro--");
        int finaltotal = 0;
        int total  =0 ;
        for (Menu menu : listMenu){
            total += menu.harga;

            System.out.println(menu.namaMenu + ", Harga :" + menu.harga + ".");
        }
        finaltotal = total - (total * (20 / 100));


        System.out.println("Total Pembayaran : "+finaltotal);
        System.out.println("Tunai : " + tunai);
        if(tunai >= finaltotal){
            tunai -= finaltotal;
        }else {
            System.out.println("Total tagihan tidak dapat dibayar");
        }

        System.out.println("Terima kasih atas kunjungan anda!");
    }

    public static void main(String[] args) {

        AddMenu("Pasta Sapi Raccoon City",200);
        AddMenu("Nasi Kuning Italia",500);
        AddMenu("Nasi Cumi Hitam Pak Kris",400);
        AddMenu("Mineral Water",250);

        PrintNota(1000);
    }
}
