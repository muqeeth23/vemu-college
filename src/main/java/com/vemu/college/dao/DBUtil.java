package com.vemu.college.dao;

import java.sql.*;
import java.util.Properties;
import java.io.InputStream;

public class DBUtil {
    private static Connection conn;

    public static Connection getConnection() {
        if (conn != null) return conn;
        try {
            Properties props = new Properties();
            InputStream is = DBUtil.class.getClassLoader().getResourceAsStream("db.properties");
            props.load(is);
            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
