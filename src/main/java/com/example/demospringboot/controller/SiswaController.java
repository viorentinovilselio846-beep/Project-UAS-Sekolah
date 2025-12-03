package com.example.demospringboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demospringboot.entity.Siswa;
import com.example.demospringboot.service.SiswaService;

@Controller
public class SiswaController {

    @Autowired
    private SiswaService siswaService;

    @GetMapping({"/siswa", "/siswa/"})
    public String siswaPage(Model model) {
        List<Siswa> siswaList = siswaService.getAllSiswa();
        model.addAttribute("siswaList", siswaList);
        model.addAttribute("siswaInfo", new Siswa());
        return "siswa.html";
    }

    @GetMapping("/siswa/{id}")
    public String siswaGetRec(Model model, @PathVariable("id") long id) {
        List<Siswa> siswaList = siswaService.getAllSiswa();
        Siswa siswaRec = siswaService.getSiswaById(id);
        model.addAttribute("siswaList", siswaList);
        model.addAttribute("siswaRec", siswaRec);
        return "siswa.html";
    }

    @PostMapping(value={"/siswa/submit/", "/siswa/submit/{id}"}, params={"add"})
    public String siswaAdd(@ModelAttribute("siswaInfo") Siswa siswaInfo) {
        siswaService.addSiswa(siswaInfo);
        return "redirect:/siswa";
    }

    @PostMapping(value="/siswa/submit/{id}", params={"edit"})
    public String siswaEdit(@ModelAttribute("siswaInfo") Siswa siswaInfo, @PathVariable("id") long id) {
        siswaService.updateSiswa(id, siswaInfo);
        return "redirect:/siswa";
    }

    @PostMapping(value="/siswa/submit/{id}", params={"delete"})
    public String siswaDelete(@PathVariable("id") long id) {
        siswaService.deleteSiswa(id);
        return "redirect:/siswa";
    }
}
