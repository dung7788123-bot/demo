/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uef.edu.vn.model.Assignment;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AssignmentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Assignment> rowMapper = new RowMapper<Assignment>() {
        @Override
        public Assignment mapRow(ResultSet rs, int rowNum) throws SQLException {
            Assignment a = new Assignment();
            a.setId(rs.getInt("id"));
            a.setClubCode(rs.getString("club_code"));
            a.setAdvisorId(rs.getString("advisor_id"));
            a.setAssignmentDate(rs.getDate("assignment_date"));
            
            // Lấy dữ liệu JOIN từ các bảng liên kết đổ vào thuộc tính hiển thị
            a.setClubName(rs.getString("club_name"));
            a.setAdvisorName(rs.getString("full_name"));
            return a;
        }
    };

    public List<Assignment> findAllWithNames() {
        String sql = "SELECT a.*, c.club_name, ad.full_name FROM assignments a " +
                     "JOIN clubs c ON a.club_code = c.club_code " +
                     "JOIN advisors ad ON a.advisor_id = ad.advisor_id";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Assignment findById(int id) {
        String sql = "SELECT a.*, c.club_name, ad.full_name FROM assignments a " +
                     "JOIN clubs c ON a.club_code = c.club_code " +
                     "JOIN advisors ad ON a.advisor_id = ad.advisor_id WHERE a.id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, rowMapper, id);
        } catch (Exception e) {
            return null;
        }
    }

    public int save(Assignment a) {
        String sql = "INSERT INTO assignments (club_code, advisor_id, assignment_date) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, a.getClubCode(), a.getAdvisorId(), a.getAssignmentDate());
    }

    public int update(Assignment a) {
        String sql = "UPDATE assignments SET club_code = ?, advisor_id = ?, assignment_date = ? WHERE id = ?";
        return jdbcTemplate.update(sql, a.getClubCode(), a.getAdvisorId(), a.getAssignmentDate(), a.getId());
    }
}
