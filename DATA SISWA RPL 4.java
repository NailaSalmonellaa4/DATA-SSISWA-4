import java.util.Scanner;

public class RPL4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        //nelaaaaa   
        System.out.println("=== Pilih Data Siswa ===");
        System.out.println("1. Putri Nayshila Maharani"); 
        System.out.println("2. Dwi Nuraini Juwita ");
        System.out.println("3. Farell Dorea Alpha Felix"); 
        System.out.println("4. Rakhean Jaya Garibaldi");
        System.out.println("5. Eka Salsabila Putri");
        System.out.print("Masukkan pilihan (1-5): ");
        pilihan = input.nextInt();

        System.out.println("\n=== Data Siswa ===");
        switch (pilihan) {
            case 1:
                System.out.println("Nama: Putri Nayshila Maharani");
                System.out.println("Asal Sekolah: SMP Al Rifaie 2");
                System.out.println("Umur: 15");
                System.out.println("Kelamin: Perempuan");
                break;
            case 2:
                System.out.println("Nama:Dwi Nuraini Juwita");
                System.out.println("Asal Sekolah: SMPN 2 NGANCAR ");
                System.out.println("Umur: 15");
                System.out.println("Kelamin: Perempuan");
                break;
            case 3:
                System.out.println("Nama: Farell Dorea Alpha Felix");
                System.out.println("Asal Sekolah: SMPK YBPK TEMPURSARI");
                System.out.println("Umur: 15");
                System.out.println("Kelamin: Laki-laki");
                break;
            case 4:
                System.out.println("Nama: Rakhean Jaya Garibaldi");                           
                System.out.println("Asal Sekolah: SMPN 2 MANTUB");
                System.out.println("Umur: 15");
                System.out.println("Kelamin: Laki-laki");
                break;
            case 5:
                System.out.println("Nama : Eka Salsabila Putri");
                System.out.println("Asal Sekolah: SMPN 1 SRONO "   );
                System.out.println("Umur: 15");
                System.out.println("Perempuan");
                break;
            default:
                System.out.println("Pilihan tidak valid!");

        
        }

        input.close();
    }
}