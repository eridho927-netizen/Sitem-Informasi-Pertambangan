/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package aplikasiridho.sistem_informasi_pertambangan;

import Koneksi.koneksi;
import java.sql.Connection;

/**
 *
 * @author Raihan
 */
public class Sistem_Informasi_Pertambangan {

     public static void main(String[] args) {

        Connection cn = koneksi.getConnection();

        if (cn != null) {
            System.out.println("Koneksi berhasil");
        } else {
            System.out.println("Koneksi gagal");
        }

    }
}
