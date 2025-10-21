public class MainApp {

    public static final int PANJANG = 2;
    public static final int LEBAR = 5;

    /**
    * @param panjang panjang persegi panjang
     * @param lebar lebar persegi panjang
     * @return hasil panjang kali lebar
    * */
    public static int HitungLuasPersegiPanjang(int panjang, int lebar){
        return panjang * lebar;
    }



    public static void main(String[] args) {
        System.out.println("Luas Persegi Panjang : " + HitungLuasPersegiPanjang(PANJANG, LEBAR));
    }
}
