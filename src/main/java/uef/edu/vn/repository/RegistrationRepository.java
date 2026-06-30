/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uef.edu.vn.model.Registration;
import java.util.List;

@Repository
public class RegistrationRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Registration> rowMapper = (rs, rowNum) -> {
        Registration r = new Registration();
        r.setRegistrationId(rs.getInt("registration_id"));
        r.setStudentId(rs.getString("student_id"));
        r.setClubCode(rs.getString("club_code"));
        r.setMembershipType(rs.getString("membership_type"));
        r.setStatus(rs.getString("status"));
        try {
            r.setStudentName(rs.getString("student_name"));
            r.setClubName(rs.getString("club_name"));
        } catch (Exception e) {
            // Khống chế lỗi nếu câu truy vấn không dùng lệnh JOIN chọn 2 cột này
        }
        return r;
    };

    // Lấy toàn bộ danh sách đơn đăng ký hiển thị cho Admin (Có kèm tên sinh viên và tên CLB)
    public List<Registration> findAll() {
        String sql = "SELECT r.*, s.full_name as student_name, c.club_name FROM registrations r " +
                     "JOIN students s ON r.student_id = s.student_id " +
                     "JOIN clubs c ON r.club_code = c.club_code ORDER BY r.registration_date DESC";
        return jdbcTemplate.query(sql, rowMapper);
    }

    // Nghiệp vụ 1: Kiểm tra xem sinh viên này đã từng đăng ký vào CLB này chưa (Tránh trùng đơn)
    public boolean exists(String studentId, String clubCode) {
        String sql = "SELECT COUNT(*) FROM registrations WHERE student_id = ? AND club_code = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, studentId, clubCode);
        return count != null && count > 0;
    }

    // Nghiệp vụ 2: Đếm số lượng thành viên đã được Approved của một CLB cụ thể để đối chiếu giới hạn tối đa
    public int countApprovedMembers(String clubCode) {
        String sql = "SELECT COUNT(*) FROM registrations WHERE club_code = ? AND status = 'Approved'";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, clubCode);
        return count != null ? count : 0;
    }

    public int save(Registration r) {
        String sql = "INSERT INTO registrations (student_id, club_code, membership_type, status) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql, r.getStudentId(), r.getClubCode(), r.getMembershipType(), "Pending");
    }

    public int updateStatus(int id, String status) {
        String sql = "UPDATE registrations SET status = ? WHERE registration_id = ?";
        return jdbcTemplate.update(sql, status, id);
    }

    public List<Registration> search(String keyword) {
        String sql = "SELECT r.*, s.full_name as student_name, c.club_name FROM registrations r " +
                     "JOIN students s ON r.student_id = s.student_id " +
                     "JOIN clubs c ON r.club_code = c.club_code " +
                     "WHERE s.full_name LIKE ? OR c.club_name LIKE ?";
        String key = "%" + keyword + "%";
        return jdbcTemplate.query(sql, rowMapper, key, key);
    }
}
