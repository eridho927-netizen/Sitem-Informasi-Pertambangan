package Controller;

//import
import Koneksi.koneksi;
import Model.ModelPenawaran;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerPenawaran {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelPenawaran penawaran) {

        try {

            String sql = "INSERT INTO penawaran VALUES('"
                    + penawaran.getNo_penawaran() + "','"
                    + penawaran.getId_barang() + "','"
                    + penawaran.getStatus() + "','"
                    + penawaran.getHarga() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Gagal menambah data.\n"
                    + "Pastikan ID Barang sudah ada.\n\n"
                    + e.getMessage()
            );
        }
    }

    public void edit(ModelPenawaran penawaran) {

        try {

            String sql = "UPDATE penawaran SET "
                    + "status='" + penawaran.getStatus() + "', "
                    + "harga='" + penawaran.getHarga() + "' "
                    + "WHERE no_penawaran='" + penawaran.getNo_penawaran() + "' "
                    + "AND id_barang='" + penawaran.getId_barang() + "'";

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

    public void hapus(int no_penawaran, int id_barang) {

        try {

            String sql = "DELETE FROM penawaran "
                    + "WHERE no_penawaran='" + no_penawaran + "' "
                    + "AND id_barang='" + id_barang + "'";

            cn.createStatement().executeUpdate(sql);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {

            String sql = "SELECT p.*, b.nama_barang "
                    + "FROM penawaran p "
                    + "JOIN barang b ON p.id_barang = b.id_barang";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("no_penawaran"),
                    rs.getString("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getString("status"),
                    rs.getString("harga")
                };

                model.addRow(data);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
}