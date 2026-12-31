/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p12.dao.jdbc.siperpus.model;

/**
 *
 * @author Raihan
 */
public record Buku(
        int id,
        String kode,
        String judul,
        String penulis,
        int tahun,
        int stok
) {

    /** Salinan buku dengan id baru. */
    public Buku denganId(int idBaru) {
        return new Buku(idBaru, kode, judul, penulis, tahun, stok);
    }

    /** Salinan buku dengan stok baru. */
    public Buku denganStok(int stokBaru) {
        return new Buku(id, kode, judul, penulis, tahun, stokBaru);
    }
}
