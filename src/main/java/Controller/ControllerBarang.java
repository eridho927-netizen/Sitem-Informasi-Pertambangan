package Controller;

//import
import Koneksi.koneksi;
import Model.ModelBarang;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerBarang {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelBarang barang) {
        try {

            String sql = "INSERT INTO barang VALUES('"
                    + barang.getId_barang() + "','"
                    + barang.getNama_barang() + "','"
                    + barang.getSpesifikasi() + "','"
                    + barang.getHarga() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void edit(ModelBarang barang) {

        try {

            String sql = "UPDATE barang SET "
                    + "nama_barang='" + barang.getNama_barang() + "', "
                    + "spesifikasi='" + barang.getSpesifikasi() + "', "
                    + "harga_satuan='" + barang.getHarga() + "' "
                    + "WHERE id_barang='" + barang.getId_barang() + "'";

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

    public void hapus(String id_barang) {

        try {

            String sql = "DELETE FROM barang "
                    + "WHERE id_barang='" + id_barang + "'";

            cn.createStatement().executeUpdate(sql);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {

            String sql = "SELECT * FROM barang";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getString("spesifikasi"),
                    rs.getString("harga_satuan")
                };

                model.addRow(data);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}