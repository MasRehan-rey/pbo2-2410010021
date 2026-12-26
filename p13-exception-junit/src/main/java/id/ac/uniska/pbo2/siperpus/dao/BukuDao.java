package id.ac.uniska.pbo2.siperpus.dao;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.List;
public interface BukuDao {
    List<Buku> semua();
    Buku cariId(int id);
    Buku tambah(Buku buku);
    void ubah(Buku buku);
    void hapus(int id);
}
