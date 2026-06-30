/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.math.BigDecimal;

/**
 *
 * @author Ridho
 */
public class ModelBarang {
    
    private int id_barang;
    private String nama_barang;
    private String spesifikasi;
    private BigDecimal harga;
    
    public int getId_barang(){
        return id_barang;
    }
    
    public String getNama_barang(){
        return nama_barang;
    }
    
    public String getSpesifikasi(){
        return spesifikasi;
    }
    
    public BigDecimal getHarga(){
        return harga;
    }
    
    public void setId_barang(int id_barang){
        this.id_barang = id_barang;
    }
    
    public void setNama_barang(String nama_barang){
        this.nama_barang = nama_barang;
    }
    
    public void setSpesifikasi (String spesifikasi){
        this.spesifikasi = spesifikasi;
    }
    
    public void setHarga(BigDecimal harga){
        this.harga = harga;
    }
}
