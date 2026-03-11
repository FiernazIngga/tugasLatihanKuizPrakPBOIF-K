/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihankuiz.kamar;

import latihankuiz.tamu.Reservasi;
import latihankuiz.exception.DataReservasiTidakValidException;

/**
 *
 * @author M S I
 */
public abstract class Kamar {
    private String kodeKamar;
    private String tipeKamar;
    private double hargaPerMalam;
    
    public Kamar(String kodeKamar, String tipeKamar, double hargaPerMalam) throws DataReservasiTidakValidException {
        if (!kodeKamar.startsWith("KM")) {
            throw new DataReservasiTidakValidException("Kode kamar harus diawali KM");
        }
        if (hargaPerMalam <= 0) {
            throw new DataReservasiTidakValidException("Harga tidak boleh dibawah sama dengan 0");
        }
        this.kodeKamar = kodeKamar;
        this.tipeKamar = tipeKamar;
        this.hargaPerMalam = hargaPerMalam;
    }
    
    public abstract double totalBiayaInap(int jumlahMalam);
    
    public String getTipeKamar() {
        return this.tipeKamar;
    }
    
    public double getHargaPerMalam() {
        return this.hargaPerMalam;
    }
}
