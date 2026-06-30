/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uef.edu.vn.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uef.edu.vn.model.Student;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class StudentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Student> rowMapper = new RowMapper<Student>() {
        @Override
        public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
            Student student = new Student();
            student.setStudentId(rs.getString("student_id"));
            student.setFullName(rs.getString("full_name"));
            student.setMajor(rs.getString("major"));
            student.setEmail(rs.getString("email"));
            student.setPhoneNumber(rs.getString("phone_number"));
            return student;
        }
    };

    public List<Student> findAll() {
        return jdbcTemplate.query("SELECT * FROM students", rowMapper);
    }

    public Student findById(String id) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM students WHERE student_id = ?", rowMapper, id);
        } catch (Exception e) {
            return null;
        }
    }

    public boolean existsById(String id) {
        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM students WHERE student_id = ?", Integer.class, id);
        return count != null && count > 0;
    }

    public int save(Student student) {
        String sql = "INSERT INTO students (student_id, full_name, major, email, phone_number) VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, student.getStudentId(), student.getFullName(), student.getMajor(), student.getEmail(), student.getPhoneNumber());
    }

    public int update(Student student) {
        String sql = "UPDATE students SET full_name = ?, major = ?, email = ?, phone_number = ? WHERE student_id = ?";
        return jdbcTemplate.update(sql, student.getFullName(), student.getMajor(), student.getEmail(), student.getPhoneNumber(), student.getStudentId());
    }
}
