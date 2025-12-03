package com.example.demospringboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Guru;
import com.example.demospringboot.repository.GuruRepository;
import java.util.List;

@Service
public class GuruService {
    @Autowired
    private GuruRepository guruRepository;

    public List<Guru> getAllGuru() {
        return guruRepository.findAll();
    }

    public Guru addGuru(Guru obj) {
        Long id = null;
        obj.setId(id);
        return guruRepository.save(obj);
    }

    public Guru getGuruById(long id) {
        return guruRepository.findById(id).orElse(null);
    }

    public Guru updateGuru(long id, Guru obj) {
        obj.setId(id);
        return guruRepository.save(obj);
    }

    public void deleteGuru(long id) {
        guruRepository.deleteById(id);
    }
}
