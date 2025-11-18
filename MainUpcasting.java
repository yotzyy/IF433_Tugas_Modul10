package week10.adhityo.id.ac.umn;

public class MainUpcasting {
    public static void main(String[] args) {
        Pekerja pekerja = new Pekerja();
        pekerja.tanyaIdentitas();
        
        pekerja = new CEO();
        pekerja.tanyaIdentitas();
        
        Karyawan karyawan = new Karyawan();
        pekerja = (Pekerja) karyawan;
        pekerja.tanyaIdentitas();
    }
}