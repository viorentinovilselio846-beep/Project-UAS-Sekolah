package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class AnggotaSekolah {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nama;

    //Constructor
    public AnggotaSekolah() {}

    public AnggotaSekolah(String nama) {
        this.nama = nama;
    }

    //Setter and Getter
    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    //method Overloading
    public String getNama(String note) {
        return (note + nama);
    }

    //Abstract Method
    public abstract String tampilkanData();
    public abstract String tampilkanPekerjaan();
}
