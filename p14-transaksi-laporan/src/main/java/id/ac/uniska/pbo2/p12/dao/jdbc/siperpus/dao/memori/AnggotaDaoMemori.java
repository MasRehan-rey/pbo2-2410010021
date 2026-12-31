package id.ac.uniska.pbo2.p12.dao.jdbc.siperpus.dao.memori;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.util.ArrayList; import java.util.Comparator; import java.util.List;
/** Implementasi AnggotaDao di memori untuk demo dan unit test tanpa database. */
public class AnggotaDaoMemori implements AnggotaDao {
    private final List<Anggota> daftar=new ArrayList<>(); private int idTerakhir;
    public List<Anggota> semua(){return daftar.stream().sorted(Comparator.comparing(Anggota::npm)).toList();}
    public List<Anggota> cari(String kataKunci){String kata=kataKunci.toLowerCase();return daftar.stream().filter(a->a.npm().contains(kata)||a.nama().toLowerCase().contains(kata)).sorted(Comparator.comparing(Anggota::npm)).toList();}
    public Anggota cariId(int id){return daftar.stream().filter(a->a.id()==id).findFirst().orElse(null);}
    public Anggota cariNpm(String npm){return daftar.stream().filter(a->a.npm().equals(npm)).findFirst().orElse(null);}
    public Anggota tambah(Anggota anggota){Anggota baru=anggota.denganId(++idTerakhir);daftar.add(baru);return baru;}
    public void ubah(Anggota anggota){for(int i=0;i<daftar.size();i++)if(daftar.get(i).id()==anggota.id()){daftar.set(i,anggota);return;}}
    public void hapus(int id){daftar.removeIf(a->a.id()==id);}
}
