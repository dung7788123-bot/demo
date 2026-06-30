/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uef.edu.vn.model.Assignment;
import uef.edu.vn.repository.AssignmentRepository;
import uef.edu.vn.repository.ClubRepository;
import uef.edu.vn.repository.AdvisorRepository;
import java.util.List;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentRepository assignmentRepository;
    
    @Autowired
    private ClubRepository clubRepository;

    @Autowired
    private AdvisorRepository advisorRepository;

    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAllWithNames();
    }

    public Assignment getAssignmentById(int id) {
        return assignmentRepository.findById(id);
    }

    public void createAssignment(Assignment assignment) {
        assignmentRepository.save(assignment);
    }

    public void updateAssignment(Assignment assignment) {
        assignmentRepository.update(assignment);
    }

    // Nghiệp vụ bổ trợ: Kiểm tra CLB hợp lệ trước khi gán
    public boolean isClubValid(String clubCode) {
        return clubRepository.existsById(clubCode);
    }
}