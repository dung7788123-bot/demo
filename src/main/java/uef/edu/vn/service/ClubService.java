/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uef.edu.vn.model.Club;
import uef.edu.vn.repository.ClubRepository;
import java.util.List;

@Service
public class ClubService {

    @Autowired
    private ClubRepository clubRepository;

    public List<Club> getAllClubs() {
        return clubRepository.findAll();
    }

    public Club getClubByCode(String code) {
        return clubRepository.findById(code);
    }

    public boolean isCodeExisted(String code) {
        return clubRepository.existsById(code);
    }

    public void createClub(Club club) {
        clubRepository.save(club);
    }

    public void updateClub(Club club) {
        clubRepository.update(club);
    }

    public List<Club> searchClubs(String keyword) {
        return clubRepository.search(keyword);
    }
}
