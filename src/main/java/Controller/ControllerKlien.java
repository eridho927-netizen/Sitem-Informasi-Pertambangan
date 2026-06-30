package Controller;

//import
import Koneksi.koneksi;
import Model.ModelKlien;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerKlien {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelKlien klien) {

        try {

            String sql = "INSERT INTO klien VALUES('"
                    + klien.getId_klien() + "','"
                    + klien.getNama_klien() + "','"
                    + klien.getAlamat() + "','"
                    + klien.getTelp() + "','"
                    + klien.getKodepos() + "','"
                    + klien.getStatus() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void edit(ModelKlien klien) {

        try {

            String sql = "UPDATE klien SET "
                    + "nama_klien='" + klien.getNama_klien() + "', "
                    + "alamat='" + klien.getAlamat() + "', "
                    + "telp='" + klien.getTelp() + "', "
                    + "kodepos='" + klien.getKodepos() + "', "
                    + "status='" + klien.getStatus() + "' "
                    + "WHERE id_klien='" + klien.getId_klien() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil diubah"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public void hapus(String id_klien) {

        try {

            String sql = "DELETE FROM klien "
                    + "WHERE id_klien='" + id_klien + "'";

            cn.createStatement().executeUpdate(sql);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {

            String sql = "SELECT * FROM klien";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("id_klien"),
                    rs.getString("nama_klien"),
                    rs.getString("alamat"),
                    rs.getString("telp"),
                    rs.getString("kodepos"),
                    rs.getString("status")
                };

                model.addRow(data);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}