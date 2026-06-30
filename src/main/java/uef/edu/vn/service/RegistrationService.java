/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uef.edu.vn.model.Club;
import uef.edu.vn.model.Registration;
import uef.edu.vn.repository.RegistrationRepository;
import uef.edu.vn.repository.ClubRepository;
import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private ClubRepository clubRepository;

    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    public List<Registration> searchRegistrations(String keyword) {
        return registrationRepository.search(keyword);
    }

    public void approveOrReject(int id, String status) {
        registrationRepository.updateStatus(id, status);
    }

    // Nghiệp vụ nộp đơn đăng ký cốt lõi của bài làm
    public String registerClub(Registration reg) {
        // Rule 1: Chặn nếu sinh viên nộp đơn trùng vào một câu lạc bộ đã đăng ký
        if (registrationRepository.exists(reg.getStudentId(), reg.getClubCode())) {
            return "DUPLICATE";
        }

        // Rule 2: Chặn nếu số thành viên đã được duyệt tham gia bằng hoặc vượt mức tối đa (maxMembers)
        Club club = clubRepository.findById(reg.getClubCode());
        if (club != null) {
            int approvedCount = registrationRepository.countApprovedMembers(reg.getClubCode());
            if (approvedCount >= club.getMaxMembers()) {
                return "FULL";
            }
        }

        // Hoàn tất điều kiện kiểm tra
        registrationRepository.save(reg);
        return "SUCCESS";
    }
}
