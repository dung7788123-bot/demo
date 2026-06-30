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
public class Club {
    @NotBlank(message = "Mã câu lạc bộ không được để trống")
    private String clubCode;

    @NotBlank(message = "Tên câu lạc bộ không được để trống")
    private String clubName;

    @NotBlank(message = "Danh mục không được để trống")
    private String category;

    private String description;

    @NotNull(message = "Ngày thành lập không được để trống")
    private Date establishmentDate;

    @NotNull(message = "Số lượng thành viên tối đa không được trống")
    @Min(value = 1, message = "Số lượng thành viên tối đa phải lớn hơn 0")
    private Integer maxMembers;

    private String status; // Open hoặc Closed

    // Constructors
    public Club() {}

    public Club(String clubCode, String clubName, String category, String description, Date establishmentDate, Integer maxMembers, String status) {
        this.clubCode = clubCode;
        this.clubName = clubName;
        this.category = category;
        this.description = description;
        this.establishmentDate = establishmentDate;
        this.maxMembers = maxMembers;
        this.status = status;
}

    public String getClubCode() {
        return clubCode;
    }

    public void setClubCode(String clubCode) {
        this.clubCode = clubCode;
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getEstablishmentDate() {
        return establishmentDate;
    }

    public void setEstablishmentDate(Date establishmentDate) {
        this.establishmentDate = establishmentDate;
    }

    public Integer getMaxMembers() {
        return maxMembers;
    }

    public void setMaxMembers(Integer maxMembers) {
        this.maxMembers = maxMembers;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
}
