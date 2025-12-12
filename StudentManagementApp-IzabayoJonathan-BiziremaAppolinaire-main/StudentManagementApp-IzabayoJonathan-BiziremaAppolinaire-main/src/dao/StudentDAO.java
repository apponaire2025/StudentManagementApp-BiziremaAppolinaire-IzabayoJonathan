package dao;

import model.Student;
import db.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void insert(Student s) throws SQLException {
        String sql = "INSERT INTO students (regno, firstname, lastname, email, phone, dob) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, s.getRegno());
        ps.setString(2, s.getFirstname());
        ps.setString(3, s.getLastname());
        ps.setString(4, s.getEmail());
        ps.setString(5, s.getPhone());
        ps.setDate(6, s.getDob());

        ps.executeUpdate();
    }

    public List<Student> getAll() throws SQLException {
        String sql = "SELECT * FROM students";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<Student> list = new ArrayList<>();

        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setRegno(rs.getString("regno"));
            s.setFirstname(rs.getString("firstname"));
            s.setLastname(rs.getString("lastname"));
            s.setEmail(rs.getString("email"));
            s.setPhone(rs.getString("phone"));
            s.setDob(rs.getDate("dob"));
            list.add(s);
        }

        return list;
    }

    public void update(Student s) throws SQLException {
        String sql = "UPDATE students SET regno=?, firstname=?, lastname=?, email=?, phone=?, dob=? WHERE id=?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, s.getRegno());
        ps.setString(2, s.getFirstname());
        ps.setString(3, s.getLastname());
        ps.setString(4, s.getEmail());
        ps.setString(5, s.getPhone());
        ps.setDate(6, s.getDob());
        ps.setInt(7, s.getId());

        ps.executeUpdate();
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id=?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
