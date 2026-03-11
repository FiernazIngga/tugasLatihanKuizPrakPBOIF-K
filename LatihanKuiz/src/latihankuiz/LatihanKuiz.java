package latihankuiz;

import java.util.Scanner;
import latihankuiz.exception.DataReservasiTidakValidException;
import latihankuiz.tamu.*;
import latihankuiz.kamar.*;

public class LatihanKuiz {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Reservasi[] daftarReservasi = new Reservasi[75];
        int jumlahData = 0;

        boolean jalan = true;

        while (jalan && jumlahData < 75) {

            try {

                System.out.println("\n=== INPUT RESERVASI ===");
                String id, nama, nik;
                while (true) {
                    System.out.print("ID Tamu: ");
                    id = input.nextLine();
                    if (id.equals("")) {
                        System.out.println("Masukkan id dengan benar tidak boleh kosong");
                    } else {
                        break;
                    }
                }
                while (true) {
                    System.out.print("Nama Tamu: ");
                    nama = input.nextLine();
                    if (nama.equals("")) {
                        System.out.println("Masukkan nama dengan benar tidak boleh kosong");
                    } else {
                        break;
                    }
                }
                while (true) {
                    System.out.print("NIK Tamu: ");
                    nik = input.nextLine();
                    if (nik.equals("")) {
                        System.out.println("Masukkan NIK dengan benar tidak boleh kosong");
                    } else {
                        break;
                    }
                }

                Tamu tamu = new Tamu(id, nama, nik);

                System.out.print("Kode Kamar: ");
                String kodeKamar = input.nextLine();

                System.out.println("Tipe Kamar");
                System.out.println("1. Standar");
                System.out.println("2. Deluxe");
                System.out.print("Pilihan: ");
                int tipe = Integer.parseInt(input.nextLine());

                System.out.print("Harga per malam: ");
                double harga = Double.parseDouble(input.nextLine());

                Kamar kamar = null;

                if (tipe == 1) {
                    kamar = new KamarStandar(kodeKamar, "Standar", harga);
                } 
                else if (tipe == 2) {
                    kamar = new KamarDeluxe(kodeKamar, "Deluxe", harga);
                } 
                else {
                    System.out.println("Tipe kamar tidak valid!");
                    continue;
                }

                System.out.print("Jumlah malam: ");
                int malam = Integer.parseInt(input.nextLine());

                Reservasi reservasi = new Reservasi(tamu, kamar, malam);

                daftarReservasi[jumlahData] = reservasi;
                jumlahData++;

                System.out.println("Reservasi berhasil disimpan!");

            } 
            catch (DataReservasiTidakValidException e) {
                System.out.println("Error: " + e.getMessage());
            } 
            catch (Exception e) {
                System.out.println("Input tidak valid!");
            }

            System.out.print("\nTambah reservasi lagi? (y/n): ");
            String lanjut = input.nextLine();

            if (lanjut.equalsIgnoreCase("n")) {
                jalan = false;
            }
        }

        // REKAP SAAT PROGRAM SELESAI
        System.out.println("\n=== REKAP RESERVASI ===");

        for (int i = 0; i < jumlahData; i++) {

            Reservasi r = daftarReservasi[i];

            System.out.println("----------------------");
            System.out.println("Nama Tamu    : " + r.getTamu().getNama());
            System.out.println("Tipe Kamar   : " + r.getKamar().getTipeKamar());
            System.out.println("Jumlah Malam : " + r.getJumlahMalam());
            System.out.println("Total Biaya  : Rp " + r.getTotalBiaya());

            if (r.getKamar() instanceof FreeBreakfeast) {
                ((FreeBreakfeast) r.getKamar()).tampilkanFasilitasSarapan();
            }
        }

        System.out.println("\nProgram selesai.");
    }
}