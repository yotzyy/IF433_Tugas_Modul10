package week10.adhityo.id.ac.umn;

public class MainDowncasting {
    public static void main(String[] args) {
        CEO c = new CEO();
        Pekerja p = new CEO();
        c = (CEO)p;
        c.tanyaPendapatan();
    }
}