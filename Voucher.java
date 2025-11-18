package week10.adhityo.id.ac.umn;

public class Voucher extends Barang {
    private double pajak;

    public Voucher(String id, String nama, double harga, int stok, double pajak) {
        super(id, nama, harga, stok);
        this.pajak = pajak;
    }

    public double getPajak() {
        return pajak;
    }

    public double getHargaJual() {
        return super.getHarga() + (super.getHarga() * pajak);
    }
}