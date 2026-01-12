//Latihan Mega
import java.util.*;
public class latihanMega{
	public static void main(String [] args){
  		 Scanner input = new Scanner(System.in);
        String namaPekerja;
        int bilanganHariBekerja = 31;
        double kadarGaji = 180.00;
        double gajiBulanan;

        System.out.println("Masukkan nama Pekerja:");
        namaPekerja = input.nextLine();

        
        do {
            System.out.println("Masukkan bilangan hari bekerja sebulan:");
            bilanganHariBekerja = input.nextInt();

            if (bilanganHariBekerja > 31) {
                System.out.println("RALAT! Bilangan Hari Bekerja Tidak Boleh Melebihi 31 Hari!!!!");
                System.out.println();
                System.out.println("Sila Masukkan Semula Bilangan Hari Bekerja:");
            }

        } while (bilanganHariBekerja > 31);

        gajiBulanan = bilanganHariBekerja * kadarGaji;

        System.out.println();
        System.out.println("SYSTEM MEMAPARKAN RUMUSAN GAJI BULNANAN BAGI PENGGUNA");
        System.out.println();
        System.out.println("===========================================================");
         System.out.println();
        System.out.println("SLIP GAJI SYARIKAT MEGA INOESTERA SDN.BHD");
        System.out.println();
        System.out.println("============================================================");
        System.out.println("Nama Pekerja         : " + namaPekerja);
        System.out.println("Bilangan Hari Bekerja:" + bilanganHariBekerja);
        System.out.println("Kadar Gaji Sehari    :" + kadarGaji);
        System.out.println("Bilangan Gaji Bulanan:" + gajiBulanan);
         System.out.println();
          System.out.println("===========================================================");
    }
}
	











































