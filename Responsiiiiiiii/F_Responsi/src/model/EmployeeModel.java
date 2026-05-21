/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class EmployeeModel {
    private int id;
    private String nama;
    private String divisi;
    private double nilai_target;
    private double nilai_disiplin;
    private double nilai_inovasi;
    private double nilai_akhir;
    private String status;
    
    public EmployeeModel(){}
    public EmployeeModel(int id, String nama, String divisi, double nilai_target, double nilai_disiplin, double nilai_inovasi, double nilai_akhir, String status){
        this.id = id;
        this.nama = nama;
        this.divisi = divisi;
        this.nilai_target = nilai_target;
        this.nilai_disiplin = nilai_disiplin;
        this.nilai_inovasi = nilai_inovasi;
        this.nilai_akhir = nilai_akhir;
        this.status = status;
    }
    
    public EmployeeModel(String nama, double nilai_target, double nilai_disiplin, double nilai_inovasi, double nilai_akhir){
        this.nama = nama;
        this.nilai_target = nilai_target;
        this.nilai_disiplin = nilai_disiplin;
        this.nilai_inovasi = nilai_inovasi;
        this.nilai_akhir = (nilai_target*50/100) + (nilai_disiplin*30/100)+(nilai_inovasi*20/100);
    }
    
    public int getId(){return id;}
    public String getNama(){return nama;}
    public String getDivisi(){return divisi;}
    public double getNilaiTarget(){return nilai_target;}
    public double getNilaiDisiplin(){return nilai_disiplin;}
    public double getNilaiInovasi(){return nilai_inovasi;}
    public double getNilaiAkhir(){return nilai_akhir;}
    public String getStatus(){return status;}
    
    public void setId(int id){this.id = id;} 
    public void setNama(String nama){this.nama = nama;}
    public void setNilaiTarget(double nilai_target){this.nilai_target = nilai_target;}
    public void setNilaiDisiplin(double nilai_disiplin){this.nilai_disiplin = nilai_disiplin;}
    public void setNilaiInovasi(double nilai_inovasi){this.nilai_inovasi = nilai_inovasi;}
    public void setNilaiAkhir(double nilai_akhir){this.nilai_akhir = nilai_akhir;}
    public void setStatus(String status){this.status = status;}
    
    public void hitungNilai(){
        this.nilai_akhir = (this.nilai_target*50/100) + (this.nilai_disiplin*30/100)+(this.nilai_inovasi*20/100);
        if(this.nilai_akhir >= 80 && this.divisi == "teknis"){
            this.status = "PROMOSI";
        }else {
            this.status = "TETAP";
        }
        if(this.nilai_akhir >= 85 && this.divisi == "pemasaran"){
            this.status = "PROMOSI";
        }else{
            this.status = "TETAP";
        }
    }  
}
