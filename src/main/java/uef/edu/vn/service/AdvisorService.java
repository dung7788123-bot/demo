/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uef.edu.vn.model.Advisor;
import uef.edu.vn.repository.AdvisorRepository;
import java.util.List;

@Service
public class AdvisorService {

    @Autowired
    private AdvisorRepository advisorRepository;

    public List<Advisor> getAllAdvisors() {
        return advisorRepository.findAll();
    }

    public Advisor getAdvisorById(String id) {
        return advisorRepository.findById(id);
    }

    public boolean isIdExisted(String id) {
        return advisorRepository.existsById(id);
    }

    public void createAdvisor(Advisor advisor) {
        advisorRepository.save(advisor);
    }

    public void updateAdvisor(Advisor advisor) {
        advisorRepository.update(advisor);
    }
}