/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.model;

import com.google.protobuf.Timestamp;
import jakarta.validation.constraints.*;

/**
 *
 * @author ADMIN
 */
public class Registration {
    private int registrationId; // Khóa chính tự tăng trong CSDL

    @NotBlank(message = "Mã số sinh viên không được để trống")
    private String studentId;

    @NotBlank(message = "Mã câu lạc bộ không được để trống")
    private String clubCode;

    @NotBlank(message = "Vui lòng chọn chức vụ thành viên")
    private String membershipType; // Member hoặc Executive Committee

    private String status; // Pending, Approved, Rejected (Mặc định: Pending)
    private Timestamp registrationDate; // Thời gian đăng ký hệ thống tự sinh

    // Các thuộc tính mở rộng để render giao diện bảng biểu công khai
    private String studentName;
    private String clubName;

    // Constructors
    public Registration() {}

    public Registration(int registrationId, String studentId, String clubCode, String membershipType, String status, Timestamp registrationDate) {
        this.registrationId = registrationId;
        this.studentId = studentId;
        this.clubCode = clubCode;
        this.membershipType = membershipType;
        this.status = status;
        this.registrationDate = registrationDate;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(int registrationId) {
        this.registrationId = registrationId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getClubCode() {
        return clubCode;
    }

    public void setClubCode(String clubCode) {
        this.clubCode = clubCode;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Timestamp registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }
    
}
