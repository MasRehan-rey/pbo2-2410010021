
package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CrudAnggotaKonsol {

    public static void main(String[] args) throws SQLException {

        // 1. Menambahkan anggota baru
        int id = tambah(
                "2410099999",
                "Rehan",
                "Teknik Informatika",
                "rehan@contoh.com"
        );

        System.out.println(
                "Anggota berhasil ditambahkan dengan ID: " + id
        );

        // 2. Menampilkan seluruh anggota
        tampilkanSemua();

        // 3. Mencari anggota berdasarkan nama
        cariNama("Rehan");

        // 4. Mengubah email berdasarkan NPM
        ubahEmail(
                "2410099999",
                "rehanbaru@contoh.com"
        );

        // 5. Menghapus anggota berdasarkan NPM
        hapusNpm("2410099999");

        // 6. Menampilkan anggota setelah dihapus
        tampilkanSemua();
    }

    // CREATE: menambahkan anggota baru
    static int tambah(
            String npm,
            String nama,
            String prodi,
            String email
    ) throws SQLException {

        String sql = "INSERT INTO anggota "
                + "(npm, nama, prodi, email) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setString(4, email);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    // READ: menampilkan seluruh anggota
    static void tampilkanSemua() throws SQLException {

        String sql = "SELECT npm, nama, prodi "
                + "FROM anggota ORDER BY npm";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nDaftar Anggota:");

            while (rs.next()) {

                System.out.printf(
                        "%-12s %-20s %-25s%n",
                        rs.getString("npm"),
                        rs.getString("nama"),
                        rs.getString("prodi")
                );
            }
        }
    }

    // READ: mencari anggota berdasarkan nama
    static void cariNama(String kata) throws SQLException {

        String sql = "SELECT npm, nama, prodi "
                + "FROM anggota WHERE nama LIKE ? "
                + "ORDER BY nama";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + kata + "%");

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println(
                        "\nHasil pencarian nama: " + kata
                );

                while (rs.next()) {

                    System.out.println(
                            rs.getString("npm") + " - "
                            + rs.getString("nama") + " - "
                            + rs.getString("prodi")
                    );
                }
            }
        }
    }

    // UPDATE: mengubah email berdasarkan NPM
    static void ubahEmail(
            String npm,
            String email
    ) throws SQLException {

        String sql = "UPDATE anggota SET email = ? "
                + "WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, npm);

            int baris = ps.executeUpdate();

            System.out.println(
                    "\nEmail diubah, baris terpengaruh: " + baris
            );
        }
    }

    // DELETE: menghapus anggota berdasarkan NPM
    static void hapusNpm(String npm) throws SQLException {

        String sql = "DELETE FROM anggota WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, npm);

            int baris = ps.executeUpdate();

            System.out.println(
                    "Anggota dihapus, baris terpengaruh: " + baris
            );
        }
    }
}
