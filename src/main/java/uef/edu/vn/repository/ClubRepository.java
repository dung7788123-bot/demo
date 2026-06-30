/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uef.edu.vn.model.Club;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ClubRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Club> rowMapper = new RowMapper<Club>() {
        @Override
        public Club mapRow(ResultSet rs, int rowNum) throws SQLException {
            Club club = new Club();
            club.setClubCode(rs.getString("club_code"));
            club.setClubName(rs.getString("club_name"));
            club.setCategory(rs.getString("category"));
            club.setDescription(rs.getString("description"));
            club.setEstablishmentDate(rs.getDate("establishment_date"));
            club.setMaxMembers(rs.getInt("max_members"));
            club.setStatus(rs.getString("status"));
            return club;
        }
    };

    public List<Club> findAll() {
        return jdbcTemplate.query("SELECT * FROM clubs", rowMapper);
    }

    public List<Club> findByStatus(String status) {
        return jdbcTemplate.query("SELECT * FROM clubs WHERE status = ?", rowMapper, status);
    }

    public Club findById(String clubCode) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM clubs WHERE club_code = ?", rowMapper, clubCode);
        } catch (Exception e) {
            return null;
        }
    }

    public boolean existsById(String clubCode) {
        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM clubs WHERE club_code = ?", Integer.class, clubCode);
        return count != null && count > 0;
    }

    public int save(Club club) {
        String sql = "INSERT INTO clubs (club_code, club_name, category, description, establishment_date, max_members, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, club.getClubCode(), club.getClubName(), club.getCategory(), club.getDescription(), club.getEstablishmentDate(), club.getMaxMembers(), club.getStatus());
    }

    public int update(Club club) {
        String sql = "UPDATE clubs SET club_name = ?, category = ?, description = ?, establishment_date = ?, max_members = ?, status = ? WHERE club_code = ?";
        return jdbcTemplate.update(sql, club.getClubName(), club.getCategory(), club.getDescription(), club.getEstablishmentDate(), club.getMaxMembers(), club.getStatus(), club.getClubCode());
    }

    public List<Club> search(String keyword) {
        String sql = "SELECT * FROM clubs WHERE club_code LIKE ? OR club_name LIKE ?";
        String key = "%" + keyword + "%";
        return jdbcTemplate.query(sql, rowMapper, key, key);
    }
}
