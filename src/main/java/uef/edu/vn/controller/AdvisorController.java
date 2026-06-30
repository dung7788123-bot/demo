/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import uef.edu.vn.model.Advisor;
import uef.edu.vn.service.AdvisorService;

@Controller
@RequestMapping("/advisors")
public class AdvisorController {

    @Autowired
    private AdvisorService advisorService;

    // Xem danh sách cố vấn
    @GetMapping
    public String listAdvisors(Model model) {
        model.addAttribute("advisors", advisorService.getAllAdvisors());
        model.addAttribute("body", "/WEB-INF/views/advisors/list.jsp");
        return "layout/main";
    }

    // Hiển thị form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("advisor", new Advisor());
        model.addAttribute("body", "/WEB-INF/views/advisors/add.jsp");
        return "layout/main";
    }

    // Lưu dữ liệu thêm mới (Bắt lỗi trùng mã cố vấn)
    @PostMapping("/save")
    public String saveAdvisor(@Valid @ModelAttribute("advisor") Advisor advisor, BindingResult result, Model model) {
        if (advisorService.isIdExisted(advisor.getAdvisorId())) {
            result.rejectValue("advisorId", "error.advisor", "Mã số cố vấn này đã tồn tại!");
        }
        if (result.hasErrors()) {
            model.addAttribute("body", "/WEB-INF/views/advisors/add.jsp");
            return "layout/main";
        }
        advisorService.createAdvisor(advisor);
        return "redirect:/advisors";
    }

    // Hiển thị form cập nhật thông tin
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        model.addAttribute("advisor", advisorService.getAdvisorById(id));
        model.addAttribute("body", "/WEB-INF/views/advisors/edit.jsp");
        return "layout/main";
    }

    // Lưu cập nhật thông tin
    @PostMapping("/update")
    public String updateAdvisor(@Valid @ModelAttribute("advisor") Advisor advisor, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("body", "/WEB-INF/views/advisors/edit.jsp");
            return "layout/main";
        }
        advisorService.updateAdvisor(advisor);
        return "redirect:/advisors";
    }
}
