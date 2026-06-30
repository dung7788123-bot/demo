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
import uef.edu.vn.model.Club;
import uef.edu.vn.service.ClubService;

@Controller
@RequestMapping("/clubs")
public class ClubController {

    @Autowired
    private ClubService clubService;

    // Xem danh sách và tìm kiếm
    @GetMapping
    public String listClubs(@RequestParam(value = "search", required = false) String search, Model model) {
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("clubs", clubService.searchClubs(search));
            model.addAttribute("keyword", search);
        } else {
            model.addAttribute("clubs", clubService.getAllClubs());
        }
        model.addAttribute("body", "/WEB-INF/views/clubs/list.jsp");
        return "layout/main";
    }

    // Hiện form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        Club club = new Club();
        club.setStatus("Open");
        model.addAttribute("club", club);
        model.addAttribute("body", "/WEB-INF/views/clubs/add.jsp");
        return "layout/main";
    }

    // Lưu form thêm mới (Có bắt lỗi trùng khóa chính)
    @PostMapping("/save")
    public String saveClub(@Valid @ModelAttribute("club") Club club, BindingResult result, Model model) {
        if (clubService.isCodeExisted(club.getClubCode())) {
            result.rejectValue("clubCode", "error.club", "Mã câu lạc bộ này đã tồn tại!");
        }
        if (result.hasErrors()) {
            model.addAttribute("body", "/WEB-INF/views/clubs/add.jsp");
            return "layout/main";
        }
        clubService.createClub(club);
        return "redirect:/clubs";
    }

    // Hiện form sửa
    @GetMapping("/edit/{code}")
    public String showEditForm(@PathVariable("code") String code, Model model) {
        model.addAttribute("club", clubService.getClubByCode(code));
        model.addAttribute("body", "/WEB-INF/views/clubs/edit.jsp");
        return "layout/main";
    }

    // Lưu cập nhật
    @PostMapping("/update")
    public String updateClub(@Valid @ModelAttribute("club") Club club, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("body", "/WEB-INF/views/clubs/edit.jsp");
            return "layout/main";
        }
        clubService.updateClub(club);
        return "redirect:/clubs";
    }
}