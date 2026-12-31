package id.ac.uniska.pbo2.p12.dao.jdbc.siperpus.model;

import java.time.LocalDate;

/** Satu transaksi peminjaman. tanggalKembali null selama buku belum dikembalikan. */
public record Peminjaman(int id, int anggotaId, int bukuId, LocalDate tanggalPinjam,
                         LocalDate jatuhTempo, LocalDate tanggalKembali, long denda) {
    public boolean sudahKembali() { return tanggalKembali != null; }
    public Peminjaman denganId(int idBaru) { return new Peminjaman(idBaru, anggotaId, bukuId, tanggalPinjam, jatuhTempo, tanggalKembali, denda); }
    public Peminjaman selesai(LocalDate tanggal, long dendaAkhir) { return new Peminjaman(id, anggotaId, bukuId, tanggalPinjam, jatuhTempo, tanggal, dendaAkhir); }
    public Peminjaman denganJatuhTempo(LocalDate tanggalBaru) { return new Peminjaman(id, anggotaId, bukuId, tanggalPinjam, tanggalBaru, tanggalKembali, denda); }
}
