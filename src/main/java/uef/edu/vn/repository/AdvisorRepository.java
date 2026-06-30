/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uef.edu.vn.model.Advisor;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AdvisorRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Advisor> rowMapper = new RowMapper<Advisor>() {
        @Override
        public Advisor mapRow(ResultSet rs, int rowNum) throws SQLException {
            Advisor advisor = new Advisor();
            advisor.setAdvisorId(rs.getString("advisor_id"));
            advisor.setFullName(rs.getString("full_name"));
            advisor.setDepartment(rs.getString("department"));
            advisor.setEmail(rs.getString("email"));
            advisor.setPhoneNumber(rs.getString("phone_number"));
            return advisor;
        }
    };

    public List<Advisor> findAll() {
        return jdbcTemplate.query("SELECT * FROM advisors", rowMapper);
    }

    public Advisor findById(String id) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM advisors WHERE advisor_id = ?", rowMapper, id);
        } catch (Exception e) {
            return null;
        }
    }

    public boolean existsById(String id) {
        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM advisors WHERE advisor_id = ?", Integer.class, id);
        return count != null && count > 0;
    }

    public int save(Advisor advisor) {
        String sql = "INSERT INTO advisors (advisor_id, full_name, department, email, phone_number) VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, advisor.getAdvisorId(), advisor.getFullName(), advisor.getDepartment(), advisor.getEmail(), advisor.getPhoneNumber());
    }

    public int update(Advisor advisor) {
        String sql = "UPDATE advisors SET full_name = ?, department = ?, email = ?, phone_number = ? WHERE advisor_id = ?";
        return jdbcTemplate.update(sql, advisor.getFullName(), advisor.getDepartment(), advisor.getEmail(), advisor.getPhoneNumber(), advisor.getAdvisorId());
    }
}
