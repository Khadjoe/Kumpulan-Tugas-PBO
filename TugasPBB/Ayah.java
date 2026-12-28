public class Ayah {
    private String nama;
    private Rumah rumahnya;

    public Ayah(String nama, Rumah rumahnya) {
        this.nama = nama;
        this.rumahnya = rumahnya;
    }

    public Rumah getRumahnya() {
        return rumahnya;
    }

    public String getNama() {
        return nama;
    }
}
