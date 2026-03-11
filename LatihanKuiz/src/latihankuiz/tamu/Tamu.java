/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihankuiz.tamu;

import latihankuiz.exception.DataReservasiTidakValidException;

/**
 *
 * @author M S I
 */
public class Tamu {
    private String idTamu;
    private String nama;
    private String nomorIdentitas;
    public Tamu(String idTamu, String nama, String nomorIdentitas) throws DataReservasiTidakValidException {
        if (nomorIdentitas.equals("")) {
            throw new DataReservasiTidakValidException("Nomor Identitas tidak boleh kosong");
        }
        this.idTamu = idTamu;
        this.nama = nama;
        this.nomorIdentitas = nomorIdentitas;
    }
    public String getNama() {
        return this.nama;
    }
}
