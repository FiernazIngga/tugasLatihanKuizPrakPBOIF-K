package latihankuiz.kamar;

import latihankuiz.exception.DataReservasiTidakValidException;

public class KamarStandar extends Kamar {
    public KamarStandar(String kodeKamar, String tipeKamar, double hargaPerMalam) throws DataReservasiTidakValidException {
        super(kodeKamar, tipeKamar, hargaPerMalam);
    }
    @Override
    public double totalBiayaInap(int jumlahMalam) {
        return (getHargaPerMalam() * jumlahMalam);
    }
}
