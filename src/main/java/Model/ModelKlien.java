/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Ridho
 */
public class ModelKlien {
    
    private int id_klien;
    private String nama_klien;
    private String alamat;
    private String telp;
    private String kodepos;
    private String status;
    
    public int getId_klien(){
        return id_klien;
    }
    
    public String getNama_klien(){
        return nama_klien;
    }
    
    public String getAlamat(){
        return alamat;
    }
    
    public String getTelp(){
        return telp;
    }
    
    public String getKodepos(){
        return kodepos;
    }
    
    public String getStatus(){
        return status;
    }
    
    public void setId_klien (int id_klien){
        this.id_klien = id_klien;
    }
    
    public void setNama_klien (String nama_klien){
        this.nama_klien = nama_klien;
    }
    
    public void setAlamat (String alamat){
        this.alamat = alamat;
    }
    
    public void setTelp (String telp){
        this.telp = telp;
    }
    
    public void setKodepos (String kodepos){
        this.kodepos = kodepos;
    }
    
    public void setStatus (String status){
        this.status = status;
    }
}
