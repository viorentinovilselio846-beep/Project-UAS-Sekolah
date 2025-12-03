package com.example.demospringboot.entity;

import jakarta.persistence.Entity;

@Entity
public class Staff extends AnggotaSekolah implements Pembayaran{
    private String posisi;
    private float salary;

    //Constructor - public
    public Staff() { super(); }

    public Staff(String nama, String p, float s) {
        super(nama);
        posisi = p;
        salary = s;
    }

    //Setter and Getter
    public void setPosisi(String p) {
        posisi = p;
    }

    public String getPosisi() {
        return posisi;
    }

    public void setSalary(float s) {
        salary = s;
    }

    public float getSalary() {
        return salary;
    }

    //Abstract Method
    public String tampilkanData() {
        return "Nama Staff = " + getNama() + " Posisi = " + posisi + " Gaji = " + salary;
    }

    public String tampilkanPekerjaan() {
        return "Pekerjaan sebagai " + posisi;
    }

    //Interface
    public void bayar() {
        System.out.println(getNama() + " Menerima gaji pokok = " + salary);
    }

    @Override
    public String toString() {
        return getNama() + ", Posisi = " + posisi + ", Gaji = " + salary;
    }
}
