package com.vemu.college.dao;

import java.sql.*;

public class StudentDAO {
    public static boolean register(String name, String email, String password) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO students(name, email, password) VALUES (?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            int i = ps.executeUpdate();
            return i > 0;
        } catch(Exception e) {e.printStackTrace();}
        return false;
    }
    public static boolean login(String email, String password) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {e.printStackTrace();}
        return false;
    }
}
