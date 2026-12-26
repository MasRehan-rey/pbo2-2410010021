package id.ac.uniska.pbo2.siperpus.model;

public record Buku(int id, String kode, String judul, String penulis, int tahunTerbit, int stok) {
    public Buku denganId(int idBaru) { return new Buku(idBaru, kode, judul, penulis, tahunTerbit, stok); }
    public Buku denganStok(int stokBaru) { return new Buku(id, kode, judul, penulis, tahunTerbit, stokBaru); }
}
