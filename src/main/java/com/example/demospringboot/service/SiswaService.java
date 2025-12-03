package com.example.demospringboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Siswa;
import com.example.demospringboot.repository.SiswaRepository;
import java.util.List;

@Service
public class SiswaService {
    @Autowired
    private SiswaRepository siswaRepository;

    public List<Siswa> getAllSiswa() {
        return siswaRepository.findAll();
    }

    public Siswa addSiswa(Siswa obj) {
        Long id = null;
        obj.setId(id);
        return siswaRepository.save(obj);
    }

    public Siswa getSiswaById(long id) {
        return siswaRepository.findById(id).orElse(null);
    }

    public Siswa updateSiswa(long id, Siswa obj) {
        obj.setId(id);
        return siswaRepository.save(obj);
    }

    public void deleteSiswa(long id) {
        siswaRepository.deleteById(id);
    }
}
