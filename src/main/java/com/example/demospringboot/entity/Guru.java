package com.example.demospringboot.entity;

import jakarta.persistence.Entity;

@Entity
public class Guru extends AnggotaSekolah implements Pembayaran{
    private String bidang;
    private float salary;

    //Constructor - public 1
    public Guru() { super(); }

    public Guru(String nama, String b, float s) {
        super(nama);
        bidang = b;
        salary = s;
    }

    //Setter and Getter
    public void setBidang(String b) {
        bidang = b;
    }

    public String getBidang() {
        return bidang;
    }

    public void setSalary(float s) {
        salary = s;
    }

    public float getSalary() {
        return salary;
    }

    //Abstract Method
    public String tampilkanData() {
        return "Nama Guru = " + getNama() + " Bidang = " + bidang + " Gaji = " + salary;
    }

    public String tampilkanPekerjaan() {
        return "Mengajar Pelajaran " + bidang;
    }

    //Interface
    public void bayar() {
        System.out.println(getNama() + " Menerima gaji pokok = " + salary);
    }

    @Override
    public String toString() {
        return getNama() + ", Bidang = " + bidang + ", Gaji = " + salary;
    }
}
