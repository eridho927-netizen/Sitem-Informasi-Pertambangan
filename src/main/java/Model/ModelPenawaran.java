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
public class ModelPenawaran {
    
    
    private int no_penawaran;
    private int id_barang;
    private String status;
    private BigDecimal harga;
    
    public int getNo_penawaran(){
        return no_penawaran;
    }
    
    public int getId_barang(){
        return id_barang;
    }
    
    public String getStatus(){
        return status;
    }
    
    public BigDecimal getHarga(){
        return harga;
    }
    
    public void setNo_penawaran(int no_penawaran){
        this.no_penawaran = no_penawaran;
    }
    
    public void setId_barang(int id_barang){
        this.id_barang = id_barang;
    }
    
    public void setStatus(String status){
        this.status = status;
    }
    
    public void setHarga(BigDecimal harga){
        this.harga = harga;
    }
}
