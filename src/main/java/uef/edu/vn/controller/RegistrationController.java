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
import uef.edu.vn.model.Registration;
import uef.edu.vn.service.RegistrationService;
import uef.edu.vn.service.ClubService;

@Controller
@RequestMapping("/registrations")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @Autowired
    private ClubService clubService;

    // === GIAO DIỆN ADMIN: Xem toàn bộ đơn đăng ký & Tìm kiếm theo Sinh viên/CLB ===
    @GetMapping("/admin")
    public String adminList(@RequestParam(value = "search", required = false) String search, Model model) {
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("registrations", registrationService.searchRegistrations(search));
            model.addAttribute("keyword", search);
        } else {
            model.addAttribute("registrations", registrationService.getAllRegistrations());
        }
        model.addAttribute("body", "/WEB-INF/views/registrations/admin_list.jsp");
        return "layout/main";
    }

    // Admin cập nhật duyệt trạng thái (Approved / Rejected)
    @PostMapping("/admin/approve")
    public String approve(@RequestParam("id") int id, @RequestParam("status") String status) {
        registrationService.approveOrReject(id, status);
        return "redirect:/registrations/admin";
    }

    // === GIAO DIỆN SINH VIÊN: Hiển thị form đăng ký ===
    @GetMapping("/student/join")
    public String showRegisterForm(Model model) {
        model.addAttribute("registration", new Registration());
        // Chỉ lấy các CLB có trạng thái "Open" cho sinh viên chọn lựa đăng ký
        model.addAttribute("clubs", clubService.getAllClubs()); 
        model.addAttribute("body", "/WEB-INF/views/registrations/student_form.jsp");
        return "layout/main";
    }

    // Xử lý nộp phiếu đăng ký kèm bắt lỗi nghiệp vụ từ tầng Service trả lên
    @PostMapping("/student/save")
    public String submitRegister(@Valid @ModelAttribute("registration") Registration reg, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("clubs", clubService.getAllClubs());
            model.addAttribute("body", "/WEB-INF/views/registrations/student_form.jsp");
            return "layout/main";
        }

        String statusResult = registrationService.registerClub(reg);
        if ("DUPLICATE".equals(statusResult)) {
            result.rejectValue("studentId", "error.registration", "Bạn đã nộp đơn đăng ký tham gia CLB này trước đó rồi!");
        } else if ("FULL".equals(statusResult)) {
            result.rejectValue("clubCode", "error.registration", "Rất tiếc! Câu lạc bộ này đã đủ số lượng thành viên tối đa.");
        }

        if (result.hasErrors()) {
            model.addAttribute("clubs", clubService.getAllClubs());
            model.addAttribute("body", "/WEB-INF/views/registrations/student_form.jsp");
            return "layout/main";
        }

        return "redirect:/registrations/admin"; // Điều hướng tạm thời về danh sách kiểm tra đơn
    }
}
