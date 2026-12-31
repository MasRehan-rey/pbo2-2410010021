package id.ac.uniska.pbo2.p12.dao.jdbc.siperpus.dao.memori;
import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao; import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
import java.util.ArrayList; import java.util.List;
/** Implementasi PeminjamanDao di memori untuk demo dan unit test tanpa database. */
public class PeminjamanDaoMemori implements PeminjamanDao {
    private final List<Peminjaman> daftar=new ArrayList<>(); private int idTerakhir;
    public Peminjaman tambah(Peminjaman p){Peminjaman baru=p.denganId(++idTerakhir);daftar.add(baru);return baru;}
    public Peminjaman cariId(int id){return daftar.stream().filter(p->p.id()==id).findFirst().orElse(null);}
    public void ubah(Peminjaman p){for(int i=0;i<daftar.size();i++)if(daftar.get(i).id()==p.id()){daftar.set(i,p);return;}}
    public int jumlahAktif(int anggotaId){return (int)daftar.stream().filter(p->p.anggotaId()==anggotaId&&!p.sudahKembali()).count();}
}
