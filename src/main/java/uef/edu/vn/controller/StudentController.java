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
import uef.edu.vn.model.Student;
import uef.edu.vn.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Xem danh sách sinh viên
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("body", "/WEB-INF/views/students/list.jsp");
        return "layout/main";
    }

    // Hiển thị form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("body", "/WEB-INF/views/students/add.jsp");
        return "layout/main";
    }

    // Xử lý lưu form (Bắt lỗi trùng mã số sinh viên MSSV)
    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute("student") Student student, BindingResult result, Model model) {
        if (studentService.isIdExisted(student.getStudentId())) {
            result.rejectValue("studentId", "error.student", "Mã số sinh viên (MSSV) này đã tồn tại trên hệ thống!");
        }
        if (result.hasErrors()) {
            model.addAttribute("body", "/WEB-INF/views/students/add.jsp");
            return "layout/main";
        }
        studentService.createStudent(student);
        return "redirect:/students";
    }

    // Hiển thị form cập nhật thông tin
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        model.addAttribute("body", "/WEB-INF/views/students/edit.jsp");
        return "layout/main";
    }

    // Lưu thông tin chỉnh sửa sinh viên
    @PostMapping("/update")
    public String updateStudent(@Valid @ModelAttribute("student") Student student, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("body", "/WEB-INF/views/students/edit.jsp");
            return "layout/main";
        }
        studentService.updateStudent(student);
        return "redirect:/students";
    }
}
