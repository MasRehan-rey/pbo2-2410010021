package id.ac.uniska.pbo2.siperpus.util;
import static org.junit.jupiter.api.Assertions.*; import java.io.IOException; import java.nio.charset.StandardCharsets; import java.nio.file.*; import java.util.List; import javax.swing.table.DefaultTableModel; import org.junit.jupiter.api.Test; import org.junit.jupiter.api.io.TempDir;
class EksporCsvTest {
 @Test void nilaiBiasaTidakDiberiPetik(){assertEquals("Pro Git",EksporCsv.sel("Pro Git"));assertEquals("3000",EksporCsv.sel(3000L));assertEquals("",EksporCsv.sel(null));}
 @Test void nilaiPemisahDanPetikDiEscape(){assertEquals("\"Java; edisi 2\"",EksporCsv.sel("Java; edisi 2"));assertEquals("\"Buku \"\"Baru\"\"\"",EksporCsv.sel("Buku \"Baru\""));}
 @Test void menulisIsiTabel(@TempDir Path dir)throws IOException{var m=new DefaultTableModel(new Object[]{"Judul","Denda"},0);m.addRow(new Object[]{"Don't Make Me Think",3000L});Path f=dir.resolve("laporan.csv");EksporCsv.tulis(m,f);String s=Files.readString(f,StandardCharsets.UTF_8);assertTrue(s.startsWith("\uFEFF"));assertTrue(s.contains("Judul;Denda"));}
}
