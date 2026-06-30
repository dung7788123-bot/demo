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
import uef.edu.vn.model.Assignment;
import uef.edu.vn.service.AssignmentService;
import uef.edu.vn.service.ClubService;
import uef.edu.vn.service.AdvisorService;

@Controller
@RequestMapping("/assignments")
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    @Autowired
    private ClubService clubService;

    @Autowired
    private AdvisorService advisorService;

    // Xem danh sách phân công cố vấn
    @GetMapping
    public String listAssignments(Model model) {
        model.addAttribute("assignments", assignmentService.getAllAssignments());
        model.addAttribute("body", "/WEB-INF/views/assignments/list.jsp");
        return "layout/main";
    }

    // Hiển thị form thêm phân công mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("assignment", new Assignment());
        // Nạp danh sách CLB và cố vấn hiện có trong CSDL để render ra thẻ <select>
        model.addAttribute("clubs", clubService.getAllClubs());
        model.addAttribute("advisors", advisorService.getAllAdvisors());
        model.addAttribute("body", "/WEB-INF/views/assignments/add.jsp");
        return "layout/main";
    }

    // Xử lý lưu phân công
    @PostMapping("/save")
    public String saveAssignment(@Valid @ModelAttribute("assignment") Assignment assignment, BindingResult result, Model model) {
        // Nghiệp vụ: Chặn gán cố vấn nếu CLB đó đột ngột bị xóa hoặc không tồn tại
        if (!assignmentService.isClubValid(assignment.getClubCode())) {
            result.rejectValue("clubCode", "error.assignment", "Câu lạc bộ được chọn không hợp lệ!");
        }
        
        if (result.hasErrors()) {
            model.addAttribute("clubs", clubService.getAllClubs());
            model.addAttribute("advisors", advisorService.getAllAdvisors());
            model.addAttribute("body", "/WEB-INF/views/assignments/add.jsp");
            return "layout/main";
        }
        assignmentService.createAssignment(assignment);
        return "redirect:/assignments";
    }
}
