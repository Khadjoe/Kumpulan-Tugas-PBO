public class PBBdemo {
    public static void main(String[] args) {
        Rumah rumahTipe36 = new Rumah(36, 100000);
        Rumah rumahTipe45 = new Rumah(45, 200000);
        Rumah rumahTipe90 = new Rumah(90, 500000);

        Ayah akbar = new Ayah("Akbar", rumahTipe36);
        Ayah bambang = new Ayah("Bambang", rumahTipe45);
        Ayah charlie = new Ayah("Charlie", rumahTipe90);

        System.out.println("Pajak Rumah " + akbar.getNama() + " (Tipe " + akbar.getRumahnya().getTipe() + ") = Rp. " + akbar.getRumahnya().hitungPBB());
        System.out.println("Pajak Rumah " + bambang.getNama() + " (Tipe " + bambang.getRumahnya().getTipe() + ") = Rp. " + bambang.getRumahnya().hitungPBB());
        System.out.println("Pajak Rumah " + charlie.getNama() + " (Tipe " + charlie.getRumahnya().getTipe() + ") = Rp. " + charlie.getRumahnya().hitungPBB());
    }
}
