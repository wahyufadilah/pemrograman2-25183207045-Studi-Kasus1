
public class Mobil extends Kendaraan{
    private boolean pakaiSopir;
    
    public Mobil(String platNomor, String merk, double tarifPerHari, boolean pakaiSopir){
        super(platNomor, merk, tarifPerHari);
        this.pakaiSopir=pakaiSopir;
    }
    public boolean isPakaiSopir(){
        return pakaiSopir;
    }
    
    @Override
    public double hitungBiayaSewa(int hari){
    double biaya = getTarifPerHari() * hari;
    if(pakaiSopir){
        biaya = biaya + (150000 * hari);
        }
        return biaya;
    }
}
