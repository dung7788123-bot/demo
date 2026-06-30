/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.model;

import jakarta.validation.constraints.*;
import java.util.Date;

/**
 *
 * @author ADMIN
 */
public class Assignment {
    private int id; // Khóa chính tự tăng (nếu thiết kế trong DB)

    @NotBlank(message = "Vui lòng chọn câu lạc bộ")
    private String clubCode;

    @NotBlank(message = "Vui lòng chọn cố vấn")
    private String advisorId;

    @NotNull(message = "Ngày phân công không được để trống")
    private Date assignmentDate;

    // Các thuộc tính bổ sung để hiển thị giao diện (DTO)
    private String clubName;
    private String advisorName;

    // Constructors
    public Assignment() {}

    public Assignment(int id, String clubCode, String advisorId, Date assignmentDate) {
        this.id = id;
        this.clubCode = clubCode;
        this.advisorId = advisorId;
        this.assignmentDate = assignmentDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClubCode() {
        return clubCode;
    }

    public void setClubCode(String clubCode) {
        this.clubCode = clubCode;
    }

    public String getAdvisorId() {
        return advisorId;
    }

    public void setAdvisorId(String advisorId) {
        this.advisorId = advisorId;
    }

    public Date getAssignmentDate() {
        return assignmentDate;
    }

    public void setAssignmentDate(Date assignmentDate) {
        this.assignmentDate = assignmentDate;
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public String getAdvisorName() {
        return advisorName;
    }

    public void setAdvisorName(String advisorName) {
        this.advisorName = advisorName;
    }
}
