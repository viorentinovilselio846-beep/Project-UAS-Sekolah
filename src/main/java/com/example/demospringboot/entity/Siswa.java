package com.example.demospringboot.entity;

import jakarta.persistence.Entity;

@Entity
public class Siswa extends AnggotaSekolah implements Pembayaran{
    private float kelas, spp;

    //Constructor - public
    public Siswa() { super(); }

    public Siswa(String nama, float k, float s) {
        super(nama);
        kelas = k;
        spp = s;
    }

    //Setter and Getter
    public void setKelas(float k) {
        kelas = k;
    }

    public float getKelas() {
        return kelas;
    }

    public void setSpp(float s) {
        spp = s;
    }

    public float getSpp() {
        return spp;
    }

    //Override Abstract Method
    public String tampilkanData() {
        return "Nama Siswa = " + getNama() + " Kelas = " + kelas + " Biaya SPP = " + spp;
    }

    public String tampilkanPekerjaan() {
        return "Belajar di kelas " + kelas;
    }

    //Interface
    public void bayar() {
        System.out.println(getNama() + " Membayar SPP sebesar = " + spp);
    }

    @Override
    public String toString() {
        return getNama() + ", Kelas = " + kelas + ", Biaya SPP = " + spp;
    }
}
