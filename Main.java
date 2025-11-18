package week10.adhityo.id.ac.umn;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Barang> daftarBarang = new ArrayList<>(); 
    static ArrayList<Order> daftarOrder = new ArrayList<>();
    static Scanner in = new Scanner(System.in);

    static int countHP = 0;
    static int countVoucher = 0;

    public static void main(String[] args) {
        seedData();
        
        while (true) {
            System.out.println("\n-------Menu Toko Voucher & HP-------");
            System.out.println("1. Pesan Barang");
            System.out.println("2. Lihat Pesanan");
            System.out.println("3. Barang Baru");
            System.out.print("Pilihan : ");
            int menu = in.nextInt();
            in.nextLine();

            switch (menu) {
                case 1: pesanBarang(); break;
                case 2: lihatPesanan(); break;
                case 3: barangBaru(); break;
                default: System.out.println("Input tidak valid");
            }
        }
    }

    public static void seedData() {
        daftarBarang.add(new Handphone("H01", "Samsung S9+", 14499000, 10, "Hitam"));
        countHP++;
        daftarBarang.add(new Voucher("V01", "Google Play", 20000, 100, 0.1));
        countVoucher++;
    }

    public static void barangBaru() {
        System.out.print("Voucher / Handphone (V/H): ");
        String tipe = in.nextLine();

        if (tipe.equalsIgnoreCase("H")) {
            System.out.print("Nama : ");
            String nama = in.nextLine();
            System.out.print("Harga : ");
            double harga = in.nextDouble();
            System.out.print("Stok : ");
            int stok = in.nextInt();
            in.nextLine();
            System.out.print("Warna : ");
            String warna = in.nextLine();

            countHP++;
            String id = "H0" + countHP;
            
            daftarBarang.add(new Handphone(id, nama, harga, stok, warna));
            System.out.println("Handphone telah berhasil diinput");

        } else if (tipe.equalsIgnoreCase("V")) {
            System.out.print("Nama : ");
            String nama = in.nextLine();
            System.out.print("Harga : ");
            double harga = in.nextDouble();
            System.out.print("Stok : ");
            int stok = in.nextInt();
            System.out.print("PPN : ");
            double ppn = in.nextDouble();
            in.nextLine();

            countVoucher++;
            String id = "V0" + countVoucher;

            daftarBarang.add(new Voucher(id, nama, harga, stok, ppn));
            System.out.println("Voucher telah berhasil diinput");
        }
    }

    public static void pesanBarang() {
        System.out.println("Daftar Barang Toko Voucher & HP");
        
        for (Barang b : daftarBarang) {
            System.out.println("ID \t: " + b.getId());
            System.out.println("Nama \t: " + b.getNama());
            
            if (b instanceof Handphone) {
                Handphone hp = (Handphone) b; 
            } else if (b instanceof Voucher) {
                Voucher v = (Voucher) b;
                System.out.println("Nominal\t: " + (int)v.getHarga());
            }
            
            System.out.println("Stok \t: " + b.getStok());
            System.out.println("Harga \t: " + (long)b.getHarga());
            System.out.println("-----------------------------------");
        }

        System.out.println("Ketik 0 untuk batal");
        System.out.print("Pesan Barang (ID) : ");
        String inputId = in.nextLine();

        if (inputId.equals("0")) return;

        Barang barangDipilih = null;
        for (Barang b : daftarBarang) {
            if (b.getId().equalsIgnoreCase(inputId)) {
                barangDipilih = b;
                break;
            }
        }

        if (barangDipilih == null) {
            System.out.println("Barang tidak ditemukan");
            return;
        }

        System.out.print("Masukkan Jumlah : ");
        int jumlah = in.nextInt();
        in.nextLine();

        if (jumlah > barangDipilih.getStok()) {
            System.out.println("Stok tidak mencukupi");
            return;
        }

        double totalHarga = 0;
        if (barangDipilih instanceof Voucher) {
            Voucher v = (Voucher) barangDipilih;
            totalHarga = v.getHargaJual() * jumlah;
        } else {
            totalHarga = barangDipilih.getHarga() * jumlah;
        }

        System.out.println(jumlah + " @ " + barangDipilih.getNama() + " dengan total harga " + (long)totalHarga);
        System.out.print("Masukkan jumlah uang : ");
        double uang = in.nextDouble();
        in.nextLine();

        if (uang < totalHarga) {
            System.out.println("Jumlah uang tidak mencukupi");
        } else {
            barangDipilih.minusStok(jumlah);
            
            String orderId = "O" + barangDipilih.getId() + "-" + daftarOrder.size();
            
            daftarOrder.add(new Order(orderId, barangDipilih, jumlah, totalHarga));
            System.out.println("Berhasil dipesan");
        }
    }

    public static void lihatPesanan() {
        System.out.println("Daftar Pesanan Toko Multiguna");
        for (Order o : daftarOrder) {
            System.out.println("ID \t: " + o.getId());
            System.out.println("Nama \t: " + o.getBarang().getNama());
            
            if (o.getBarang() instanceof Voucher) {
                Voucher v = (Voucher) o.getBarang();
                System.out.println("Nominal\t: " + (int)v.getHarga());
            }
            
            System.out.println("Jumlah \t: " + o.getJumlah());
            System.out.println("Total \t: " + (long)o.getTotal());
            System.out.println("-------------------------");
        }
    }
}