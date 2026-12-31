
package id.ac.uniska.pbo2.p12.dao.jdbc.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.p12.dao.jdbc.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.p12.dao.jdbc.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.p12.dao.jdbc.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.p12.dao.jdbc.siperpus.view.JendelaBuku;
import javax.swing.SwingUtilities;

/**
 * Titik awal aplikasi. Menggunakan MySQL melalui BukuDaoJdbc.
 */
public class AplikasiBuku {

    public static void main(String[] args) {

        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {

            BukuDao dao = new BukuDaoJdbc();

            JendelaBuku jendela =
                    new JendelaBuku("SiPerpus: Data Buku (MySQL)");

            new BukuController(dao, jendela.getBukuPanel());

            jendela.setVisible(true);
        });
    }
}
