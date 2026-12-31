package id.ac.uniska.pbo2.siperpus.util;
import static org.junit.jupiter.api.Assertions.*; import java.time.LocalDate; import org.junit.jupiter.api.Test;
class FormatTest { @Test void tanggalRoundTrip(){var d=LocalDate.of(2026,12,31);assertEquals(d,Format.parseTanggal("31/12/2026"));assertEquals("31/12/2026",Format.tanggal(d));} @Test void tanggalTidakValidDitolak(){assertThrows(java.time.format.DateTimeParseException.class,()->Format.parseTanggal("31/02/2026"));} @Test void rupiahMemuatNilai(){assertTrue(Format.rupiah(3000).contains("3.000"));} }
