package com.example.demospringboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demospringboot.entity.Guru;
import com.example.demospringboot.service.GuruService;

@Controller
public class GuruController {

    @Autowired
    private GuruService guruService;

    @GetMapping({"/guru", "/guru/"})
    public String guruPage(Model model) {
        List<Guru> guruList = guruService.getAllGuru();
        model.addAttribute("guruList", guruList);
        model.addAttribute("guruInfo", new Guru());
        return "guru.html";
    }

    @GetMapping("/guru/{id}")
    public String guruGetRec(Model model, @PathVariable("id") long id) {
        List<Guru> guruList = guruService.getAllGuru();
        Guru guruRec = guruService.getGuruById(id);
        model.addAttribute("guruList", guruList);
        model.addAttribute("guruRec", guruRec);
        return "guru.html";
    }

    @PostMapping(value={"/guru/submit/", "/guru/submit/{id}"}, params={"add"})
    public String guruAdd(@ModelAttribute("guruInfo") Guru guruInfo) {
        guruService.addGuru(guruInfo);
        return "redirect:/guru";
    }

    @PostMapping(value="/guru/submit/{id}", params={"edit"})
    public String guruEdit(@ModelAttribute("guruInfo") Guru guruInfo, @PathVariable("id") long id) {
        guruService.updateGuru(id, guruInfo);
        return "redirect:/guru";
    }

    @PostMapping(value="/guru/submit/{id}", params={"delete"})
    public String guruDelete(@PathVariable("id") long id) {
        guruService.deleteGuru(id);
        return "redirect:/guru";
    }

    @GetMapping("/guru/bayar/{id}")
    public String guruBayar(@PathVariable("id") long id, Model model) {
    Guru g = guruService.getGuruById(id);
    if(g != null) {
        String pesan = g.getNama() + " Menerima gaji pokok = " + g.getSalary();
        model.addAttribute("pesanBayar", pesan);
    }
    model.addAttribute("guruList", guruService.getAllGuru());
    model.addAttribute("guruInfo", new Guru());
    return "guru.html";
    }
}
