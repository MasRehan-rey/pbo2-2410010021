package id.ac.uniska.pbo2.siperpus.dao.memori;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.List;
public class BukuDaoMemori implements BukuDao {
    private final List<Buku> daftar = new ArrayList<>(); private int idTerakhir;
    public List<Buku> semua() { return List.copyOf(daftar); }
    public Buku cariId(int id) { return daftar.stream().filter(b -> b.id()==id).findFirst().orElse(null); }
    public Buku tambah(Buku buku) { Buku baru=buku.denganId(++idTerakhir); daftar.add(baru); return baru; }
    public void ubah(Buku buku) { for(int i=0;i<daftar.size();i++) if(daftar.get(i).id()==buku.id()){daftar.set(i,buku);return;} }
    public void hapus(int id) { daftar.removeIf(b -> b.id()==id); }
}
