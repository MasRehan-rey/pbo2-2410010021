package id.ac.uniska.pbo2.p12.dao.jdbc.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
/** Kontrak akses data peminjaman. */
public interface PeminjamanDao {
    Peminjaman tambah(Peminjaman peminjaman);
    Peminjaman cariId(int id);
    void ubah(Peminjaman peminjaman);
    int jumlahAktif(int anggotaId);
}
