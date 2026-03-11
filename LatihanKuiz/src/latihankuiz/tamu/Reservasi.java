package latihankuiz.tamu;

import latihankuiz.exception.DataReservasiTidakValidException;
import latihankuiz.kamar.Kamar;

public class Reservasi {
   private Tamu tamu;
   private Kamar kamar;
   private int jumlahMalam;
   public Reservasi(Tamu tamu, Kamar kamar, int jumlahMalam) throws DataReservasiTidakValidException {
       if (jumlahMalam <= 0) {
            throw new DataReservasiTidakValidException("Harga tidak boleh dibawah sama dengan 0");
        }
        this.tamu = tamu;
        this.kamar = kamar;
        this.jumlahMalam = jumlahMalam;
    }
   public double getTotalBiaya() {
        return kamar.totalBiayaInap(jumlahMalam);
    }

    public Tamu getTamu() {
        return tamu;
    }

    public Kamar getKamar() {
        return kamar;
    }

    public int getJumlahMalam() {
        return jumlahMalam;
    }
}
