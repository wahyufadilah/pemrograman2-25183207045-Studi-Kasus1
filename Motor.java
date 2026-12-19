
public class Motor extends Kendaraan{
    public Motor(String platNomor, String merk, double tarifPerHari){
        super(platNomor, merk, tarifPerHari);
    }
    
    @Override
    public double hitungBiayaSewa(int hari){
        double biaya = getTarifPerHari() * hari;
        if(hari >= 3){
            biaya = biaya - (biaya * 0.10);
        }
        return biaya;
    }
}
