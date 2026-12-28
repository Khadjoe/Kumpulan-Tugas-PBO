public class Rumah {
    private int tipe;
    private double harga;

    public Rumah(int tipe, double harga){
        this.tipe = tipe;
        this.harga = harga;
    }

    public int getTipe() {
        return tipe;
    }

    public double getHarga() {
        return harga;
    }

    public double hitungPBB(){
        if(tipe == 36){
            return harga * 0.04;
        } else if(tipe == 45){
            return harga * 0.06;
        } else if(tipe > 45){
            return harga * 0.09;
        } else {
            return 0;
        }
    }


}