package com.portal.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
     

    static {
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
        }
         catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return  DriverManager.getConnection("jdbc:mysql://localhost:3306/assignment_portal","root","@anushka11Shinde");
    }
}



// Use "root" as the user, and your exact password string
