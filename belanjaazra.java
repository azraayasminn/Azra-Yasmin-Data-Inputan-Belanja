import java.util.Scanner;

public class belanjaazra {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Masukkan nama barang");
        String namabarang1 = input.nextLine();
        System.out.println("Masukkan harga barang");
        double hargabarang1 = input.nextInt();
        input.nextLine();

        System.out.println("Masukkan nama barang");
        String namabarang2 = input.nextLine();
        System.out.println("Masukkan harga barang");
        double hargabarang2 = input.nextInt();
        input.nextLine();

        System.out.println("=================");
        System.out.println("Barang yang dibeli : "+namabarang1+" dan "+namabarang2+" ");
        System.out.println("Harga : "+hargabarang1+" dan "+hargabarang2+"");
    }

}
