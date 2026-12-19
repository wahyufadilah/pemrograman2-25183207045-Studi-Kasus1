import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        
        ArrayList<Kendaraan> daftar = new ArrayList<Kendaraan>();
        daftar.add(new Mobil("N 1234 AB", "Avanza", 350000, true));
        daftar.add(new Motor("N 5678 CD", "Vario", 80000));
        
        int[] lama = {2,3};
        
        System.out.println("=== Info Kendaraan ===");
        for(int i = 0; i < daftar.size(); i++){
            daftar.get(i).tampilkanInfo();
            System.out.println();
        }
        
        System.out.println("=== Biaya Sewa ===");
        double total = 0;
        for(int i = 0; i < daftar.size(); i++){
        Kendaraan k = daftar.get(i);
        double biaya = k.hitungBiayaSewa(lama[i]);
        String jenis = "";
        if(k instanceof Mobil){
            jenis = "Mobil";
        } else if(k instanceof Motor){
            jenis = "Motor";
        }
        System.out.println(jenis+" "+k.getMerk()+" ("+k.getPlatNomor()+") - "+lama[i]+" hari : "+Kendaraan.formatRupiah(biaya));
        total = total + biaya;
        }
    System.out.println("Total biaya sewa : "+Kendaraan.formatRupiah(total));
    }
}
