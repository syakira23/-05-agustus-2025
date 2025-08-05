import java.util.Scanner;

public class BelanjaBarangSyakira {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Masukan Nama Barang1");
        String namaBarang1 = input.nextLine();

        System.out.println("Harga Barang1");
        double hargaBarang1 = input.nextDouble();

        System.out.println("Masukan Nama Barang2");
        String namaBarang2 = input.next();

        System.out.println("Harga Barang1");
        double hargaBarang2 = input.nextDouble();


        System.out.println("=====================");
        System.out.println("Barang1"+namaBarang1);
        System.out.println("Barang2"+namaBarang2);


    }
    
}
