package com.example.demospringboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demospringboot.entity.Staff;
import com.example.demospringboot.service.StaffService;

@Controller
public class StaffController {

    @Autowired
    private StaffService staffService;

    @GetMapping({"/staff", "/staff/"})
    public String staffPage(Model model) {
        List<Staff> staffList = staffService.getAllStaff();
        model.addAttribute("staffList", staffList);
        model.addAttribute("staffInfo", new Staff());
        return "staff.html";
    }

    @GetMapping("/staff/{id}")
    public String staffGetRec(Model model, @PathVariable("id") long id) {
        List<Staff> staffList = staffService.getAllStaff();
        Staff staffRec = staffService.getStaffById(id);
        model.addAttribute("staffList", staffList);
        model.addAttribute("staffRec", staffRec);
        return "staff.html";
    }

    @PostMapping(value={"/staff/submit/", "/staff/submit/{id}"}, params={"add"})
    public String staffAdd(@ModelAttribute("staffInfo") Staff staffInfo) {
        staffService.addStaff(staffInfo);
        return "redirect:/staff";
    }

    @PostMapping(value="/staff/submit/{id}", params={"edit"})
    public String staffEdit(@ModelAttribute("staffInfo") Staff staffInfo, @PathVariable("id") long id) {
        staffService.updateStaff(id, staffInfo);
        return "redirect:/staff";
    }

    @PostMapping(value="/staff/submit/{id}", params={"delete"})
    public String staffDelete(@PathVariable("id") long id) {
        staffService.deleteStaff(id);
        return "redirect:/staff";
    }

        @GetMapping("/staff/bayar/{id}")
    public String staffBayar(@PathVariable("id") long id, Model model) {
    Staff g = staffService.getStaffById(id);
    if(g != null) {
        String pesan = g.getNama() + " Menerima gaji pokok = " + g.getSalary();
        model.addAttribute("pesanBayar", pesan);
    }
    model.addAttribute("staffList", staffService.getAllStaff());
    model.addAttribute("staffInfo", new Staff());
    return "staff.html";
    }
}
