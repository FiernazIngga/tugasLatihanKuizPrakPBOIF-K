package latihankuiz.kamar;

import latihankuiz.exception.DataReservasiTidakValidException;

public class KamarDeluxe extends Kamar implements FreeBreakfeast {
    public KamarDeluxe(String kodeKamar, String tipeKamar, double hargaPerMalam) throws DataReservasiTidakValidException {
        super(kodeKamar, tipeKamar, hargaPerMalam);
    }
    @Override
    public double totalBiayaInap(int jumlahMalam) {
        return ((getHargaPerMalam() * jumlahMalam) + 300000);
    }
    @Override
    public void tampilkanFasilitasSarapan() {
        System.out.println("Gratis sarapan untuk 2 Orang");
    }
}
